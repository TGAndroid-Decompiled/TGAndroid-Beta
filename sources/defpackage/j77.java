package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j77 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final kv7 c;
    public final Serializable d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Object h;

    public j77(t77 t77Var, String str, boolean z, TLRPC.User user, String str2, wl7 wl7Var, String str3) {
        this.c = t77Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = wl7Var;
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
        kv7 kv7Var = this.c;
        switch (b) {
            case 0:
                bm.f3(new qw6((t77) kv7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj3, (String) obj4, (wl7) obj2, (String) serializable, (byte) 4));
                return;
            default:
                nga ngaVar = (nga) kv7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj4;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj3;
                zfa zfaVar = (zfa) obj2;
                boolean z2 = this.b;
                if (tL_error != null && vg4.r(tL_error.text)) {
                    int c = vg4.c(tL_error.text);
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
                        ngaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, zfaVar, Boolean.valueOf(z2)}, arrayList4);
                        return;
                    } else if (zfaVar != null) {
                        if (c >= 0 && (zArr = zfaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = zfaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                zfaVar.r = true;
                            } else {
                                boolean[] zArr2 = zfaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[zfaVar.x.size()];
                                    zfaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            bm.f3(new k85(ngaVar, tLObject2, c, zfaVar, arrayList2, z2, (byte) 4));
                            return;
                        }
                    }
                }
                bm.f3(new zea(ngaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLObject2));
                return;
        }
    }

    public j77(nga ngaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, zfa zfaVar, boolean z) {
        this.c = ngaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = zfaVar;
        this.b = z;
    }
}
