package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m77 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final nv7 c;
    public final Serializable d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Object h;

    public m77(w77 w77Var, String str, boolean z, TLRPC.User user, String str2, zl7 zl7Var, String str3) {
        this.c = w77Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = zl7Var;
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
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                bm.f3(new tw6((w77) nv7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj3, (String) obj4, (zl7) obj2, (String) serializable, (byte) 4));
                return;
            default:
                qga qgaVar = (qga) nv7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj4;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj3;
                cga cgaVar = (cga) obj2;
                boolean z2 = this.b;
                if (tL_error != null && xg4.r(tL_error.text)) {
                    int c = xg4.c(tL_error.text);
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
                        qgaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, cgaVar, Boolean.valueOf(z2)}, arrayList4);
                        return;
                    } else if (cgaVar != null) {
                        if (c >= 0 && (zArr = cgaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = cgaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                cgaVar.r = true;
                            } else {
                                boolean[] zArr2 = cgaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[cgaVar.x.size()];
                                    cgaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            bm.f3(new m85(qgaVar, tLObject2, c, cgaVar, arrayList2, z2, (byte) 4));
                            return;
                        }
                    }
                }
                bm.f3(new cfa(qgaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLObject2));
                return;
        }
    }

    public m77(qga qgaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, cga cgaVar, boolean z) {
        this.c = qgaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = cgaVar;
        this.b = z;
    }
}
