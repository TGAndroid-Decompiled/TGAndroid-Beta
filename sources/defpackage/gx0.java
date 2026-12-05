package defpackage;

import android.animation.AnimatorSet;
public final class gx0 implements tu3 {
    public final byte a;
    public final Object b;

    public gx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(axa axaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((co) obj).e();
                return;
            case 1:
                u31 u31Var = (u31) obj;
                if (u31Var.d == axaVar) {
                    u31Var.d = null;
                    return;
                }
                return;
            case 2:
                j21 j21Var = (j21) obj;
                if (!z) {
                    j21Var.run();
                    return;
                }
                return;
            case 3:
                mb1 mb1Var = (mb1) obj;
                axa axaVar2 = mb1Var.F;
                if (axaVar2 != null) {
                    axaVar2.d();
                    mb1Var.F = null;
                    return;
                }
                return;
            case 4:
                w22 w22Var = (w22) obj;
                if (w22Var.R3 == axaVar && (animatorSet = w22Var.y) != null && !animatorSet.isRunning()) {
                    no1 no1Var = w22Var.T3;
                    w22Var.T3 = null;
                    if (no1Var != null) {
                        no1Var.run();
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
                ir7 ir7Var = (ir7) obj;
                if (ir7Var.e) {
                    f = ir7Var.b;
                }
                ir7Var.a = f;
                ir7Var.e = false;
                ir7Var.g.q1();
                return;
            case 7:
                f98 f98Var = (f98) obj;
                if (axaVar == f98Var.c) {
                    f98Var.c = null;
                    return;
                }
                return;
            case 8:
                ((dj8) obj).E();
                return;
            case 9:
                uea ueaVar = (uea) obj;
                ueaVar.r = false;
                ueaVar.dismiss();
                return;
            case 10:
                wea weaVar = (wea) obj;
                weaVar.s = false;
                weaVar.r = false;
                if (!z) {
                    axaVar.d();
                }
                if (axaVar == weaVar.f) {
                    weaVar.f = null;
                    return;
                }
                return;
            case 11:
                fla flaVar = (fla) obj;
                flaVar.v1.setVisibility(8);
                flaVar.q2.setVisibility(8);
                dla dlaVar = flaVar.C1;
                dlaVar.f = null;
                dlaVar.f();
                flaVar.s2 = null;
                flaVar.D2 = false;
                return;
            case 12:
                fla flaVar2 = ((nka) obj).d;
                flaVar2.w1.setVisibility(8);
                flaVar2.x1.setVisibility(8);
                flaVar2.p2.setVisibility(8);
                flaVar2.s2 = null;
                return;
            case 13:
                ((ila) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((vzc) obj).f(z, f);
                return;
            default:
                x1d x1dVar = (x1d) obj;
                x1dVar.b0 = null;
                x1dVar.c0 = 1.0f;
                x1dVar.G0();
                return;
        }
    }
}
