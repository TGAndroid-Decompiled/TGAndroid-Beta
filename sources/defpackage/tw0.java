package defpackage;

import android.animation.AnimatorSet;
import java.util.Arrays;
import java.util.Iterator;
public final class tw0 implements xt3 {
    public final byte a;
    public final Object b;

    public tw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(uua uuaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((on) obj).e();
                return;
            case 1:
                h31 h31Var = (h31) obj;
                if (h31Var.d == uuaVar) {
                    h31Var.d = null;
                    return;
                }
                return;
            case 2:
                w11 w11Var = (w11) obj;
                if (!z) {
                    w11Var.run();
                    return;
                }
                return;
            case 3:
                za1 za1Var = (za1) obj;
                uua uuaVar2 = za1Var.F;
                if (uuaVar2 != null) {
                    uuaVar2.d();
                    za1Var.F = null;
                    return;
                }
                return;
            case 4:
                j22 j22Var = (j22) obj;
                if (j22Var.R3 == uuaVar && (animatorSet = j22Var.y) != null && !animatorSet.isRunning()) {
                    co1 co1Var = j22Var.T3;
                    j22Var.T3 = null;
                    if (co1Var != null) {
                        co1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                c52 c52Var = (c52) obj;
                c52Var.x0 = null;
                c52Var.y0 = 1.0f;
                c52Var.A0();
                return;
            case 6:
                fq7 fq7Var = (fq7) obj;
                if (fq7Var.e) {
                    f = fq7Var.b;
                }
                fq7Var.a = f;
                fq7Var.e = false;
                hq7 hq7Var = fq7Var.f;
                eq7[] eq7VarArr = hq7Var.b;
                fq7 fq7Var2 = hq7Var.V;
                if (!hq7Var.h) {
                    hq7Var.U0();
                    if (!fq7Var2.b()) {
                        Iterator it = hq7Var.W.values().iterator();
                        boolean z2 = false;
                        while (it.hasNext()) {
                            fq7 fq7Var3 = (fq7) it.next();
                            if (fq7Var3.b()) {
                                z2 = true;
                            } else if (fq7Var3.b == fq7Var2.b) {
                                it.remove();
                            }
                        }
                        for (fq7 fq7Var4 : hq7Var.X.values()) {
                            z2 |= fq7Var4.b();
                        }
                        if (!z2) {
                            Arrays.fill(hq7Var.Y, (Object) null);
                            for (eq7 eq7Var : eq7VarArr) {
                                dq7 dq7Var = eq7Var.g;
                                if (zo8.A(dq7Var)) {
                                    int i = dq7.w3;
                                    dq7Var.R1();
                                }
                            }
                            for (int i2 = 0; i2 < eq7VarArr.length; i2++) {
                                hq7Var.a1(i2);
                                hq7Var.Y0(i2);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                h78 h78Var = (h78) obj;
                if (uuaVar == h78Var.c) {
                    h78Var.c = null;
                    return;
                }
                return;
            case 8:
                ((gh8) obj).E();
                return;
            case 9:
                yca ycaVar = (yca) obj;
                ycaVar.q = false;
                ycaVar.dismiss();
                return;
            case 10:
                ada adaVar = (ada) obj;
                adaVar.s = false;
                adaVar.r = false;
                if (!z) {
                    uuaVar.d();
                }
                if (uuaVar == adaVar.f) {
                    adaVar.f = null;
                    return;
                }
                return;
            case 11:
                jja jjaVar = (jja) obj;
                jjaVar.v1.setVisibility(8);
                jjaVar.q2.setVisibility(8);
                hja hjaVar = jjaVar.C1;
                hjaVar.f = null;
                hjaVar.f();
                jjaVar.s2 = null;
                jjaVar.D2 = false;
                return;
            case 12:
                jja jjaVar2 = ((ria) obj).d;
                jjaVar2.w1.setVisibility(8);
                jjaVar2.x1.setVisibility(8);
                jjaVar2.p2.setVisibility(8);
                jjaVar2.s2 = null;
                return;
            case 13:
                ((mja) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((jxc) obj).f(z, f);
                return;
            default:
                pzc pzcVar = (pzc) obj;
                pzcVar.b0 = null;
                pzcVar.c0 = 1.0f;
                pzcVar.G0();
                return;
        }
    }
}
