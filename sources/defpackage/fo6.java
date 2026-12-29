package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fo6 implements RequestDelegate {
    public final byte a = 1;
    public final Serializable b;
    public final boolean c;
    public final Serializable d;
    public final ax7 e;
    public final Object f;
    public final Object g;
    public final Object h;

    public fo6(po6 po6Var, jac jacVar, hac hacVar, String str, boolean z, String str2, tmd tmdVar) {
        this.e = po6Var;
        this.f = jacVar;
        this.g = hacVar;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = tmdVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean[] zArr;
        Object obj;
        switch (this.a) {
            case 0:
                po6 po6Var = (po6) this.e;
                jac jacVar = (jac) this.f;
                hac hacVar = (hac) this.g;
                String str = (String) this.b;
                boolean z2 = this.c;
                String str2 = (String) this.d;
                tmd tmdVar = (tmd) this.h;
                kp6 kp6Var = po6Var.y0;
                if (tLObject instanceof y1d) {
                    i3 = ((e) kp6Var).currentAccount;
                    yua n = yua.n(i3);
                    y1d y1dVar = (y1d) tLObject;
                    if (jacVar != null && (jacVar.flags & 2) != 0) {
                        i4 = jacVar.matched_subscription_id;
                    } else if (hacVar != null && (hacVar.flags & 1) != 0) {
                        i4 = hacVar.subscription_id;
                    } else {
                        i4 = -1;
                    }
                    int i5 = i4;
                    js3 js3Var = Utilities.d;
                    xma xmaVar = new xma(n, i5, y1dVar, str, (byte) 6);
                    str = str;
                    js3Var.b(xmaVar);
                } else if (tL_error != null) {
                    i = ((e) kp6Var).currentAccount;
                    Utilities.d.b(new uka(yua.n(i), tL_error, str, (byte) 9));
                }
                if (z2 && tL_error != null && "SIM_BIND_STORE_FAILED".equals(tL_error.text)) {
                    i2 = ((e) kp6Var).currentAccount;
                    yua.n(i2).u(null);
                    nm.i3(new j35(po6Var, str2, hacVar, jacVar, str, (byte) 20), 2000L);
                    return;
                }
                nm.h3(new un6(po6Var, tL_error, tmdVar, (byte) 4));
                return;
            case 1:
                nm.h3(new ay6((d97) this.e, (String) this.b, this.c, tLObject, (k2d) this.f, (String) this.d, (cn7) this.g, (String) this.h, (byte) 4));
                return;
            default:
                oha ohaVar = (oha) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                aha ahaVar = (aha) this.h;
                boolean z3 = this.c;
                if (tL_error != null && rh4.r(tL_error.text)) {
                    int c = rh4.c(tL_error.text);
                    if (arrayList != null) {
                        ArrayList arrayList4 = new ArrayList(arrayList);
                        if (c >= 0) {
                            for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                                if (c == i6) {
                                    obj = arrayList4.get(i6);
                                } else {
                                    obj = null;
                                }
                                arrayList4.set(i6, obj);
                            }
                        }
                        ohaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, ahaVar, Boolean.valueOf(z3)}, arrayList4);
                        return;
                    } else if (ahaVar != null) {
                        if (c >= 0 && (zArr = ahaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = ahaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                ahaVar.r = true;
                            } else {
                                boolean[] zArr2 = ahaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[ahaVar.x.size()];
                                    ahaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            nm.h3(new da5(ohaVar, tLMethod, c, ahaVar, arrayList2, z3, (byte) 3));
                            return;
                        }
                    }
                }
                nm.h3(new zfa(ohaVar, tL_error, tLObject, z3, arrayList2, arrayList3, tLMethod));
                return;
        }
    }

    public fo6(d97 d97Var, String str, boolean z, k2d k2dVar, String str2, cn7 cn7Var, String str3) {
        this.e = d97Var;
        this.b = str;
        this.c = z;
        this.f = k2dVar;
        this.d = str2;
        this.g = cn7Var;
        this.h = str3;
    }

    public fo6(oha ohaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, aha ahaVar, boolean z) {
        this.e = ohaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = ahaVar;
        this.c = z;
    }
}
