package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n37 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final hq7 c;
    public final Serializable d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Object h;

    public n37(x37 x37Var, String str, boolean z, TLRPC.User user, String str2, uh7 uh7Var, String str3) {
        this.c = x37Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = uh7Var;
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
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                hl.d3(new us6((x37) hq7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj3, (String) obj4, (uh7) obj2, (String) serializable, (byte) 4));
                return;
            default:
                kba kbaVar = (kba) hq7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj4;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj3;
                vaa vaaVar = (vaa) obj2;
                boolean z2 = this.b;
                if (tL_error != null && zd4.r(tL_error.text)) {
                    int c = zd4.c(tL_error.text);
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
                        kbaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, vaaVar, Boolean.valueOf(z2)}, arrayList4);
                        return;
                    } else if (vaaVar != null) {
                        if (c >= 0 && (zArr = vaaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = vaaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                vaaVar.r = true;
                            } else {
                                boolean[] zArr2 = vaaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[vaaVar.x.size()];
                                    vaaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            hl.d3(new i45(kbaVar, tLObject2, c, vaaVar, arrayList2, z2, (byte) 4));
                            return;
                        }
                    }
                }
                hl.d3(new v9a(kbaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLObject2));
                return;
        }
    }

    public n37(kba kbaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, vaa vaaVar, boolean z) {
        this.c = kbaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = vaaVar;
        this.b = z;
    }
}
