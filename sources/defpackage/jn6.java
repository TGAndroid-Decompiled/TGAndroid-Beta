package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jn6 implements RequestDelegate {
    public final byte a = 0;
    public final Serializable b;
    public final boolean c;
    public final Serializable d;
    public final uv7 e;
    public final Object f;
    public final Object g;
    public final Object h;

    public jn6(un6 un6Var, s7c s7cVar, q7c q7cVar, String str, boolean z, String str2, yjd yjdVar) {
        this.e = un6Var;
        this.f = s7cVar;
        this.g = q7cVar;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = yjdVar;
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
                un6 un6Var = (un6) this.e;
                s7c s7cVar = (s7c) this.f;
                q7c q7cVar = (q7c) this.g;
                String str = (String) this.b;
                boolean z2 = this.c;
                String str2 = (String) this.d;
                yjd yjdVar = (yjd) this.h;
                po6 po6Var = un6Var.y0;
                if (tLObject instanceof ezc) {
                    i3 = ((e) po6Var).currentAccount;
                    eta n = eta.n(i3);
                    ezc ezcVar = (ezc) tLObject;
                    if (s7cVar != null && (s7cVar.flags & 2) != 0) {
                        i4 = s7cVar.matched_subscription_id;
                    } else if (q7cVar != null && (q7cVar.flags & 1) != 0) {
                        i4 = q7cVar.subscription_id;
                    } else {
                        i4 = -1;
                    }
                    int i5 = i4;
                    is3 is3Var = Utilities.d;
                    yma ymaVar = new yma(n, i5, ezcVar, str, (byte) 5);
                    str = str;
                    is3Var.b(ymaVar);
                } else if (tL_error != null) {
                    i = ((e) po6Var).currentAccount;
                    Utilities.d.b(new xna((byte) 7, eta.n(i), tL_error, str));
                }
                if (z2 && tL_error != null && "SIM_BIND_STORE_FAILED".equals(tL_error.text)) {
                    i2 = ((e) po6Var).currentAccount;
                    eta.n(i2).u(null);
                    nm.i3(new i35(un6Var, str2, q7cVar, s7cVar, str, (byte) 20), 2000L);
                    return;
                }
                nm.h3(new in6((Object) un6Var, (Object) tL_error, (Object) yjdVar, (byte) 3));
                return;
            case 1:
                nm.h3(new uw6((x77) this.e, (String) this.b, this.c, tLObject, (qzc) this.f, (String) this.d, (xl7) this.g, (String) this.h, (byte) 4));
                return;
            default:
                vfa vfaVar = (vfa) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                hfa hfaVar = (hfa) this.h;
                boolean z3 = this.c;
                if (tL_error != null && qh4.r(tL_error.text)) {
                    int c = qh4.c(tL_error.text);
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
                        vfaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, hfaVar, Boolean.valueOf(z3)}, arrayList4);
                        return;
                    } else if (hfaVar != null) {
                        if (c >= 0 && (zArr = hfaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = hfaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                hfaVar.r = true;
                            } else {
                                boolean[] zArr2 = hfaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[hfaVar.x.size()];
                                    hfaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            nm.h3(new ca5(vfaVar, tLMethod, c, hfaVar, arrayList2, z3, (byte) 3));
                            return;
                        }
                    }
                }
                nm.h3(new gea(vfaVar, tL_error, tLObject, z3, arrayList2, arrayList3, tLMethod));
                return;
        }
    }

    public jn6(x77 x77Var, String str, boolean z, qzc qzcVar, String str2, xl7 xl7Var, String str3) {
        this.e = x77Var;
        this.b = str;
        this.c = z;
        this.f = qzcVar;
        this.d = str2;
        this.g = xl7Var;
        this.h = str3;
    }

    public jn6(vfa vfaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, hfa hfaVar, boolean z) {
        this.e = vfaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = hfaVar;
        this.c = z;
    }
}
