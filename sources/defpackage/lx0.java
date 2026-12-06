package defpackage;

import android.animation.AnimatorSet;
public final class lx0 implements xu3 {
    public final byte a;
    public final Object b;

    public lx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(jxa jxaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((io) obj).e();
                return;
            case 1:
                z31 z31Var = (z31) obj;
                if (z31Var.d == jxaVar) {
                    z31Var.d = null;
                    return;
                }
                return;
            case 2:
                o21 o21Var = (o21) obj;
                if (!z) {
                    o21Var.run();
                    return;
                }
                return;
            case 3:
                rb1 rb1Var = (rb1) obj;
                jxa jxaVar2 = rb1Var.F;
                if (jxaVar2 != null) {
                    jxaVar2.d();
                    rb1Var.F = null;
                    return;
                }
                return;
            case 4:
                b32 b32Var = (b32) obj;
                if (b32Var.R3 == jxaVar && (animatorSet = b32Var.y) != null && !animatorSet.isRunning()) {
                    to1 to1Var = b32Var.T3;
                    b32Var.T3 = null;
                    if (to1Var != null) {
                        to1Var.run();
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
                or7 or7Var = (or7) obj;
                if (or7Var.e) {
                    f = or7Var.b;
                }
                or7Var.a = f;
                or7Var.e = false;
                or7Var.g.t1();
                return;
            case 7:
                m98 m98Var = (m98) obj;
                if (jxaVar == m98Var.c) {
                    m98Var.c = null;
                    return;
                }
                return;
            case 8:
                ((lj8) obj).E();
                return;
            case 9:
                ffa ffaVar = (ffa) obj;
                ffaVar.r = false;
                ffaVar.dismiss();
                return;
            case 10:
                hfa hfaVar = (hfa) obj;
                hfaVar.s = false;
                hfaVar.r = false;
                if (!z) {
                    jxaVar.d();
                }
                if (jxaVar == hfaVar.f) {
                    hfaVar.f = null;
                    return;
                }
                return;
            case 11:
                qla qlaVar = (qla) obj;
                qlaVar.v1.setVisibility(8);
                qlaVar.q2.setVisibility(8);
                ola olaVar = qlaVar.C1;
                olaVar.f = null;
                olaVar.f();
                qlaVar.s2 = null;
                qlaVar.D2 = false;
                return;
            case 12:
                qla qlaVar2 = ((yka) obj).d;
                qlaVar2.w1.setVisibility(8);
                qlaVar2.x1.setVisibility(8);
                qlaVar2.p2.setVisibility(8);
                qlaVar2.s2 = null;
                return;
            case 13:
                ((tla) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((c0d) obj).f(z, f);
                return;
            default:
                e2d e2dVar = (e2d) obj;
                e2dVar.b0 = null;
                e2dVar.c0 = 1.0f;
                e2dVar.G0();
                return;
        }
    }
}
