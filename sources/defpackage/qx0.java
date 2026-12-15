package defpackage;

import android.animation.AnimatorSet;
public final class qx0 implements pv3 {
    public final byte a;
    public final Object b;

    public qx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(mza mzaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qo) obj).e();
                return;
            case 1:
                e41 e41Var = (e41) obj;
                if (e41Var.d == mzaVar) {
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
                mza mzaVar2 = zb1Var.F;
                if (mzaVar2 != null) {
                    mzaVar2.d();
                    zb1Var.F = null;
                    return;
                }
                return;
            case 4:
                b32 b32Var = (b32) obj;
                if (b32Var.R3 == mzaVar && (animatorSet = b32Var.y) != null && !animatorSet.isRunning()) {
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
                jt7 jt7Var = (jt7) obj;
                if (jt7Var.e) {
                    f = jt7Var.b;
                }
                jt7Var.a = f;
                jt7Var.e = false;
                jt7Var.g.x1();
                return;
            case 7:
                nb8 nb8Var = (nb8) obj;
                if (mzaVar == nb8Var.c) {
                    nb8Var.c = null;
                    return;
                }
                return;
            case 8:
                ((ml8) obj).E();
                return;
            case 9:
                aha ahaVar = (aha) obj;
                ahaVar.r = false;
                ahaVar.dismiss();
                return;
            case 10:
                cha chaVar = (cha) obj;
                chaVar.s = false;
                chaVar.r = false;
                if (!z) {
                    mzaVar.d();
                }
                if (mzaVar == chaVar.f) {
                    chaVar.f = null;
                    return;
                }
                return;
            case 11:
                tna tnaVar = (tna) obj;
                tnaVar.v1.setVisibility(8);
                tnaVar.q2.setVisibility(8);
                rna rnaVar = tnaVar.C1;
                rnaVar.f = null;
                rnaVar.f();
                tnaVar.s2 = null;
                tnaVar.D2 = false;
                return;
            case 12:
                tna tnaVar2 = ((ana) obj).d;
                tnaVar2.w1.setVisibility(8);
                tnaVar2.x1.setVisibility(8);
                tnaVar2.p2.setVisibility(8);
                tnaVar2.s2 = null;
                return;
            case 13:
                ((wna) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((o2d) obj).f(z, f);
                return;
            default:
                t4d t4dVar = (t4d) obj;
                t4dVar.b0 = null;
                t4dVar.c0 = 1.0f;
                t4dVar.H0();
                return;
        }
    }
}
