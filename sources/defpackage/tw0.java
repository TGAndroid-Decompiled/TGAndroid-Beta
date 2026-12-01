package defpackage;

import android.animation.AnimatorSet;
import java.util.Arrays;
import java.util.Iterator;
public final class tw0 implements yt3 {
    public final byte a;
    public final Object b;

    public tw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(tua tuaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((on) obj).e();
                return;
            case 1:
                h31 h31Var = (h31) obj;
                if (h31Var.d == tuaVar) {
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
                tua tuaVar2 = za1Var.F;
                if (tuaVar2 != null) {
                    tuaVar2.d();
                    za1Var.F = null;
                    return;
                }
                return;
            case 4:
                j22 j22Var = (j22) obj;
                if (j22Var.R3 == tuaVar && (animatorSet = j22Var.y) != null && !animatorSet.isRunning()) {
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
                eq7 eq7Var = (eq7) obj;
                if (eq7Var.e) {
                    f = eq7Var.b;
                }
                eq7Var.a = f;
                eq7Var.e = false;
                gq7 gq7Var = eq7Var.f;
                dq7[] dq7VarArr = gq7Var.b;
                eq7 eq7Var2 = gq7Var.U;
                if (!gq7Var.h) {
                    gq7Var.M0();
                    if (!eq7Var2.b()) {
                        Iterator it = gq7Var.V.values().iterator();
                        boolean z2 = false;
                        while (it.hasNext()) {
                            eq7 eq7Var3 = (eq7) it.next();
                            if (eq7Var3.b()) {
                                z2 = true;
                            } else if (eq7Var3.b == eq7Var2.b) {
                                it.remove();
                            }
                        }
                        for (eq7 eq7Var4 : gq7Var.W.values()) {
                            z2 |= eq7Var4.b();
                        }
                        if (!z2) {
                            Arrays.fill(gq7Var.X, (Object) null);
                            for (dq7 dq7Var : dq7VarArr) {
                                cq7 cq7Var = dq7Var.f;
                                if (yo8.A(cq7Var)) {
                                    int i = cq7.w3;
                                    cq7Var.R1();
                                }
                            }
                            for (int i2 = 0; i2 < dq7VarArr.length; i2++) {
                                gq7Var.Q0(i2);
                                gq7Var.O0(i2);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                g78 g78Var = (g78) obj;
                if (tuaVar == g78Var.c) {
                    g78Var.c = null;
                    return;
                }
                return;
            case 8:
                ((fh8) obj).E();
                return;
            case 9:
                xca xcaVar = (xca) obj;
                xcaVar.q = false;
                xcaVar.dismiss();
                return;
            case 10:
                zca zcaVar = (zca) obj;
                zcaVar.s = false;
                zcaVar.r = false;
                if (!z) {
                    tuaVar.d();
                }
                if (tuaVar == zcaVar.f) {
                    zcaVar.f = null;
                    return;
                }
                return;
            case 11:
                ija ijaVar = (ija) obj;
                ijaVar.v1.setVisibility(8);
                ijaVar.q2.setVisibility(8);
                gja gjaVar = ijaVar.C1;
                gjaVar.f = null;
                gjaVar.f();
                ijaVar.s2 = null;
                ijaVar.D2 = false;
                return;
            case 12:
                ija ijaVar2 = ((qia) obj).d;
                ijaVar2.w1.setVisibility(8);
                ijaVar2.x1.setVisibility(8);
                ijaVar2.p2.setVisibility(8);
                ijaVar2.s2 = null;
                return;
            case 13:
                ((lja) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((ixc) obj).f(z, f);
                return;
            default:
                nzc nzcVar = (nzc) obj;
                nzcVar.b0 = null;
                nzcVar.c0 = 1.0f;
                nzcVar.F0();
                return;
        }
    }
}
