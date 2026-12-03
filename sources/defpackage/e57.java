package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e57 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final zr7 c;
    public final Serializable d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Object h;

    public e57(o57 o57Var, String str, boolean z, TLRPC.User user, String str2, oj7 oj7Var, String str3) {
        this.c = o57Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = oj7Var;
        this.f = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        boolean[] zArr;
        Object obj;
        byte b = this.a;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Serializable serializable = this.f;
        Object obj4 = this.e;
        Serializable serializable2 = this.d;
        zr7 zr7Var = this.c;
        switch (b) {
            case 0:
                ol.d3(new ku6((o57) zr7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj3, (String) obj4, (oj7) obj2, (String) serializable, (byte) 4));
                return;
            default:
                cda cdaVar = (cda) zr7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj4;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj3;
                oca ocaVar = (oca) obj2;
                boolean z2 = this.b;
                if (tL_error != null && pf4.r(tL_error.text)) {
                    int c = pf4.c(tL_error.text);
                    if (arrayList != null) {
                        ArrayList arrayList4 = new ArrayList(arrayList);
                        if (c >= 0) {
                            for (int i = 0; i < arrayList4.size(); i++) {
                                if (c == i) {
                                    obj = arrayList4.get(i);
                                } else {
                                    obj = null;
                                }
                                arrayList4.set(i, obj);
                            }
                        }
                        cdaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, ocaVar, Boolean.valueOf(z2)}, arrayList4);
                        return;
                    } else if (ocaVar != null) {
                        if (c >= 0 && (zArr = ocaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = ocaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                ocaVar.r = true;
                            } else {
                                boolean[] zArr2 = ocaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[ocaVar.x.size()];
                                    ocaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            ol.d3(new z55(cdaVar, tLObject2, c, ocaVar, arrayList2, z2, (byte) 4));
                            return;
                        }
                    }
                }
                ol.d3(new nba(cdaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLObject2));
                return;
        }
    }

    public e57(cda cdaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, oca ocaVar, boolean z) {
        this.c = cdaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = ocaVar;
        this.b = z;
    }
}
