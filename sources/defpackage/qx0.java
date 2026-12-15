package defpackage;

import android.animation.AnimatorSet;
public final class qx0 implements nv3 {
    public final byte a;
    public final Object b;

    public qx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(jza jzaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qo) obj).e();
                return;
            case 1:
                e41 e41Var = (e41) obj;
                if (e41Var.d == jzaVar) {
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
                zb1 zb1Var = (zb1) obj;
                jza jzaVar2 = zb1Var.F;
                if (jzaVar2 != null) {
                    jzaVar2.d();
                    zb1Var.F = null;
                    return;
                }
                return;
            case 4:
                b32 b32Var = (b32) obj;
                if (b32Var.R3 == jzaVar && (animatorSet = b32Var.y) != null && !animatorSet.isRunning()) {
                    ip1 ip1Var = b32Var.T3;
                    b32Var.T3 = null;
                    if (ip1Var != null) {
                        ip1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                u52 u52Var = (u52) obj;
                u52Var.x0 = null;
                u52Var.y0 = 1.0f;
                u52Var.B0();
                return;
            case 6:
                gt7 gt7Var = (gt7) obj;
                if (gt7Var.e) {
                    f = gt7Var.b;
                }
                gt7Var.a = f;
                gt7Var.e = false;
                gt7Var.g.x1();
                return;
            case 7:
                kb8 kb8Var = (kb8) obj;
                if (jzaVar == kb8Var.c) {
                    kb8Var.c = null;
                    return;
                }
                return;
            case 8:
                ((jl8) obj).E();
                return;
            case 9:
                xga xgaVar = (xga) obj;
                xgaVar.r = false;
                xgaVar.dismiss();
                return;
            case 10:
                zga zgaVar = (zga) obj;
                zgaVar.s = false;
                zgaVar.r = false;
                if (!z) {
                    jzaVar.d();
                }
                if (jzaVar == zgaVar.f) {
                    zgaVar.f = null;
                    return;
                }
                return;
            case 11:
                qna qnaVar = (qna) obj;
                qnaVar.v1.setVisibility(8);
                qnaVar.q2.setVisibility(8);
                ona onaVar = qnaVar.C1;
                onaVar.f = null;
                onaVar.f();
                qnaVar.s2 = null;
                qnaVar.D2 = false;
                return;
            case 12:
                qna qnaVar2 = ((xma) obj).d;
                qnaVar2.w1.setVisibility(8);
                qnaVar2.x1.setVisibility(8);
                qnaVar2.p2.setVisibility(8);
                qnaVar2.s2 = null;
                return;
            case 13:
                ((tna) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((f2d) obj).f(z, f);
                return;
            default:
                j4d j4dVar = (j4d) obj;
                j4dVar.b0 = null;
                j4dVar.c0 = 1.0f;
                j4dVar.H0();
                return;
        }
    }
}
