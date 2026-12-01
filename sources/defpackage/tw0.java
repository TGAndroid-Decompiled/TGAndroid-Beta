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
    public final void a(qua quaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((on) obj).e();
                return;
            case 1:
                h31 h31Var = (h31) obj;
                if (h31Var.d == quaVar) {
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
                qua quaVar2 = za1Var.F;
                if (quaVar2 != null) {
                    quaVar2.d();
                    za1Var.F = null;
                    return;
                }
                return;
            case 4:
                j22 j22Var = (j22) obj;
                if (j22Var.R3 == quaVar && (animatorSet = j22Var.y) != null && !animatorSet.isRunning()) {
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
                bq7 bq7Var = (bq7) obj;
                if (bq7Var.e) {
                    f = bq7Var.b;
                }
                bq7Var.a = f;
                bq7Var.e = false;
                dq7 dq7Var = bq7Var.f;
                aq7[] aq7VarArr = dq7Var.b;
                bq7 bq7Var2 = dq7Var.U;
                if (!dq7Var.h) {
                    dq7Var.K0();
                    if (!bq7Var2.b()) {
                        Iterator it = dq7Var.V.values().iterator();
                        boolean z2 = false;
                        while (it.hasNext()) {
                            bq7 bq7Var3 = (bq7) it.next();
                            if (bq7Var3.b()) {
                                z2 = true;
                            } else if (bq7Var3.b == bq7Var2.b) {
                                it.remove();
                            }
                        }
                        for (bq7 bq7Var4 : dq7Var.W.values()) {
                            z2 |= bq7Var4.b();
                        }
                        if (!z2) {
                            Arrays.fill(dq7Var.X, (Object) null);
                            for (aq7 aq7Var : aq7VarArr) {
                                zp7 zp7Var = aq7Var.f;
                                if (vo8.A(zp7Var)) {
                                    int i = zp7.w3;
                                    zp7Var.R1();
                                }
                            }
                            for (int i2 = 0; i2 < aq7VarArr.length; i2++) {
                                dq7Var.O0(i2);
                                dq7Var.M0(i2);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                d78 d78Var = (d78) obj;
                if (quaVar == d78Var.c) {
                    d78Var.c = null;
                    return;
                }
                return;
            case 8:
                ((ch8) obj).E();
                return;
            case 9:
                uca ucaVar = (uca) obj;
                ucaVar.q = false;
                ucaVar.dismiss();
                return;
            case 10:
                wca wcaVar = (wca) obj;
                wcaVar.s = false;
                wcaVar.r = false;
                if (!z) {
                    quaVar.d();
                }
                if (quaVar == wcaVar.f) {
                    wcaVar.f = null;
                    return;
                }
                return;
            case 11:
                fja fjaVar = (fja) obj;
                fjaVar.v1.setVisibility(8);
                fjaVar.q2.setVisibility(8);
                dja djaVar = fjaVar.C1;
                djaVar.f = null;
                djaVar.f();
                fjaVar.s2 = null;
                fjaVar.D2 = false;
                return;
            case 12:
                fja fjaVar2 = ((nia) obj).d;
                fjaVar2.w1.setVisibility(8);
                fjaVar2.x1.setVisibility(8);
                fjaVar2.p2.setVisibility(8);
                fjaVar2.s2 = null;
                return;
            case 13:
                ((ija) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((fxc) obj).f(z, f);
                return;
            default:
                kzc kzcVar = (kzc) obj;
                kzcVar.b0 = null;
                kzcVar.c0 = 1.0f;
                kzcVar.F0();
                return;
        }
    }
}
