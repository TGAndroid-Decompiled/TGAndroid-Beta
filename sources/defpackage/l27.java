package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class l27 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final ap7 c;
    public final Serializable d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Object h;

    public l27(v27 v27Var, String str, boolean z, TLRPC.User user, String str2, rg7 rg7Var, String str3) {
        this.c = v27Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = rg7Var;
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
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                gl.d3(new rr6((v27) ap7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj3, (String) obj4, (rg7) obj2, (String) serializable, (byte) 4));
                return;
            default:
                eaa eaaVar = (eaa) ap7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj4;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj3;
                p9a p9aVar = (p9a) obj2;
                boolean z2 = this.b;
                if (tL_error != null && td4.r(tL_error.text)) {
                    int c = td4.c(tL_error.text);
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
                        eaaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, p9aVar, Boolean.valueOf(z2)}, arrayList4);
                        return;
                    } else if (p9aVar != null) {
                        if (c >= 0 && (zArr = p9aVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = p9aVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                p9aVar.r = true;
                            } else {
                                boolean[] zArr2 = p9aVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[p9aVar.x.size()];
                                    p9aVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            gl.d3(new n35(eaaVar, tLObject2, c, p9aVar, arrayList2, z2, (byte) 4));
                            return;
                        }
                    }
                }
                gl.d3(new o8a(eaaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLObject2));
                return;
        }
    }

    public l27(eaa eaaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, p9a p9aVar, boolean z) {
        this.c = eaaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = p9aVar;
        this.b = z;
    }
}
