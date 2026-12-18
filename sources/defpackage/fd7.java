package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fd7 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final r18 c;
    public final Serializable d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Object h;

    public fd7(pd7 pd7Var, String str, boolean z, TLRPC.User user, String str2, sr7 sr7Var, String str3) {
        this.c = pd7Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = sr7Var;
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
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                cm.f3(new o27((pd7) r18Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj3, (String) obj4, (sr7) obj2, (String) serializable, (byte) 4));
                return;
            default:
                noa noaVar = (noa) r18Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj4;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj3;
                zna znaVar = (zna) obj2;
                boolean z2 = this.b;
                if (tL_error != null && mk4.r(tL_error.text)) {
                    int c = mk4.c(tL_error.text);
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
                        noaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, znaVar, Boolean.valueOf(z2)}, arrayList4);
                        return;
                    } else if (znaVar != null) {
                        if (c >= 0 && (zArr = znaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = znaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                znaVar.r = true;
                            } else {
                                boolean[] zArr2 = znaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[znaVar.x.size()];
                                    znaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            cm.f3(new dd5(noaVar, tLObject2, c, znaVar, arrayList2, z2, (byte) 4));
                            return;
                        }
                    }
                }
                cm.f3(new zma(noaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLObject2));
                return;
        }
    }

    public fd7(noa noaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, zna znaVar, boolean z) {
        this.c = noaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = znaVar;
        this.b = z;
    }
}
