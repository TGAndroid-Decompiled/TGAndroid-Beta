package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q57 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final nt7 c;
    public final Serializable d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Object h;

    public q57(a67 a67Var, String str, boolean z, TLRPC.User user, String str2, ak7 ak7Var, String str3) {
        this.c = a67Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = ak7Var;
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
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                pl.e3(new wu6((a67) nt7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj3, (String) obj4, (ak7) obj2, (String) serializable, (byte) 4));
                return;
            default:
                kea keaVar = (kea) nt7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj4;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj3;
                wda wdaVar = (wda) obj2;
                boolean z2 = this.b;
                if (tL_error != null && ag4.r(tL_error.text)) {
                    int c = ag4.c(tL_error.text);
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
                        keaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, wdaVar, Boolean.valueOf(z2)}, arrayList4);
                        return;
                    } else if (wdaVar != null) {
                        if (c >= 0 && (zArr = wdaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = wdaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                wdaVar.r = true;
                            } else {
                                boolean[] zArr2 = wdaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[wdaVar.x.size()];
                                    wdaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            pl.e3(new j65(keaVar, tLObject2, c, wdaVar, arrayList2, z2, (byte) 4));
                            return;
                        }
                    }
                }
                pl.e3(new wca(keaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLObject2));
                return;
        }
    }

    public q57(kea keaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, wda wdaVar, boolean z) {
        this.c = keaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = wdaVar;
        this.b = z;
    }
}
