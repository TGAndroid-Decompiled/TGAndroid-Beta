package defpackage;

import android.animation.AnimatorSet;
import java.util.Arrays;
import java.util.Iterator;
public final class fx0 implements ru3 {
    public final byte a;
    public final Object b;

    public fx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(mva mvaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bo) obj).e();
                return;
            case 1:
                t31 t31Var = (t31) obj;
                if (t31Var.d == mvaVar) {
                    t31Var.d = null;
                    return;
                }
                return;
            case 2:
                i21 i21Var = (i21) obj;
                if (!z) {
                    i21Var.run();
                    return;
                }
                return;
            case 3:
                lb1 lb1Var = (lb1) obj;
                mva mvaVar2 = lb1Var.F;
                if (mvaVar2 != null) {
                    mvaVar2.d();
                    lb1Var.F = null;
                    return;
                }
                return;
            case 4:
                w22 w22Var = (w22) obj;
                if (w22Var.R3 == mvaVar && (animatorSet = w22Var.y) != null && !animatorSet.isRunning()) {
                    po1 po1Var = w22Var.T3;
                    w22Var.T3 = null;
                    if (po1Var != null) {
                        po1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                p52 p52Var = (p52) obj;
                p52Var.x0 = null;
                p52Var.y0 = 1.0f;
                p52Var.A0();
                return;
            case 6:
                uq7 uq7Var = (uq7) obj;
                if (uq7Var.e) {
                    f = uq7Var.b;
                }
                uq7Var.a = f;
                uq7Var.e = false;
                wq7 wq7Var = uq7Var.f;
                tq7[] tq7VarArr = wq7Var.b;
                uq7 uq7Var2 = wq7Var.V;
                if (!wq7Var.h) {
                    wq7Var.V0();
                    if (!uq7Var2.b()) {
                        Iterator it = wq7Var.W.values().iterator();
                        boolean z2 = false;
                        while (it.hasNext()) {
                            uq7 uq7Var3 = (uq7) it.next();
                            if (uq7Var3.b()) {
                                z2 = true;
                            } else if (uq7Var3.b == uq7Var2.b) {
                                it.remove();
                            }
                        }
                        for (uq7 uq7Var4 : wq7Var.X.values()) {
                            z2 |= uq7Var4.b();
                        }
                        if (!z2) {
                            Arrays.fill(wq7Var.Y, (Object) null);
                            for (tq7 tq7Var : tq7VarArr) {
                                sq7 sq7Var = tq7Var.g;
                                if (np8.A(sq7Var)) {
                                    int i = sq7.w3;
                                    sq7Var.S1();
                                }
                            }
                            for (int i2 = 0; i2 < tq7VarArr.length; i2++) {
                                wq7Var.b1(i2);
                                wq7Var.Z0(i2);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                w78 w78Var = (w78) obj;
                if (mvaVar == w78Var.c) {
                    w78Var.c = null;
                    return;
                }
                return;
            case 8:
                ((vh8) obj).E();
                return;
            case 9:
                mda mdaVar = (mda) obj;
                mdaVar.q = false;
                mdaVar.dismiss();
                return;
            case 10:
                oda odaVar = (oda) obj;
                odaVar.s = false;
                odaVar.r = false;
                if (!z) {
                    mvaVar.d();
                }
                if (mvaVar == odaVar.f) {
                    odaVar.f = null;
                    return;
                }
                return;
            case 11:
                yja yjaVar = (yja) obj;
                yjaVar.v1.setVisibility(8);
                yjaVar.q2.setVisibility(8);
                wja wjaVar = yjaVar.C1;
                wjaVar.f = null;
                wjaVar.f();
                yjaVar.s2 = null;
                yjaVar.D2 = false;
                return;
            case 12:
                yja yjaVar2 = ((gja) obj).d;
                yjaVar2.w1.setVisibility(8);
                yjaVar2.x1.setVisibility(8);
                yjaVar2.p2.setVisibility(8);
                yjaVar2.s2 = null;
                return;
            case 13:
                ((bka) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((eyc) obj).f(z, f);
                return;
            default:
                j0d j0dVar = (j0d) obj;
                j0dVar.b0 = null;
                j0dVar.c0 = 1.0f;
                j0dVar.G0();
                return;
        }
    }
}
