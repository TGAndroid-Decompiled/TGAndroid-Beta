package defpackage;

import android.animation.AnimatorSet;
public final class qx0 implements zu3 {
    public final byte a;
    public final Object b;

    public qx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(zxa zxaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((po) obj).e();
                return;
            case 1:
                e41 e41Var = (e41) obj;
                if (e41Var.d == zxaVar) {
                    e41Var.d = null;
                    return;
                }
                return;
            case 2:
                t21 t21Var = (t21) obj;
                if (!z) {
                    t21Var.run();
                    return;
                }
                return;
            case 3:
                wb1 wb1Var = (wb1) obj;
                zxa zxaVar2 = wb1Var.F;
                if (zxaVar2 != null) {
                    zxaVar2.d();
                    wb1Var.F = null;
                    return;
                }
                return;
            case 4:
                b32 b32Var = (b32) obj;
                if (b32Var.R3 == zxaVar && (animatorSet = b32Var.y) != null && !animatorSet.isRunning()) {
                    wo1 wo1Var = b32Var.T3;
                    b32Var.T3 = null;
                    if (wo1Var != null) {
                        wo1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                u52 u52Var = (u52) obj;
                u52Var.x0 = null;
                u52Var.y0 = 1.0f;
                u52Var.A0();
                return;
            case 6:
                js7 js7Var = (js7) obj;
                if (js7Var.e) {
                    f = js7Var.b;
                }
                js7Var.a = f;
                js7Var.e = false;
                js7Var.g.y1();
                return;
            case 7:
                ia8 ia8Var = (ia8) obj;
                if (zxaVar == ia8Var.c) {
                    ia8Var.c = null;
                    return;
                }
                return;
            case 8:
                ((ik8) obj).E();
                return;
            case 9:
                sfa sfaVar = (sfa) obj;
                sfaVar.r = false;
                sfaVar.dismiss();
                return;
            case 10:
                ufa ufaVar = (ufa) obj;
                ufaVar.s = false;
                ufaVar.r = false;
                if (!z) {
                    zxaVar.d();
                }
                if (zxaVar == ufaVar.f) {
                    ufaVar.f = null;
                    return;
                }
                return;
            case 11:
                gma gmaVar = (gma) obj;
                gmaVar.v1.setVisibility(8);
                gmaVar.q2.setVisibility(8);
                ema emaVar = gmaVar.C1;
                emaVar.f = null;
                emaVar.f();
                gmaVar.s2 = null;
                gmaVar.D2 = false;
                return;
            case 12:
                gma gmaVar2 = ((nla) obj).d;
                gmaVar2.w1.setVisibility(8);
                gmaVar2.x1.setVisibility(8);
                gmaVar2.p2.setVisibility(8);
                gmaVar2.s2 = null;
                return;
            case 13:
                ((jma) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((m0d) obj).f(z, f);
                return;
            default:
                p2d p2dVar = (p2d) obj;
                p2dVar.b0 = null;
                p2dVar.c0 = 1.0f;
                p2dVar.H0();
                return;
        }
    }
}
