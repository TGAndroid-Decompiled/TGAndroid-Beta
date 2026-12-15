package defpackage;

import android.animation.AnimatorSet;
public final class qx0 implements qv3 {
    public final byte a;
    public final Object b;

    public qx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(nza nzaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qo) obj).e();
                return;
            case 1:
                e41 e41Var = (e41) obj;
                if (e41Var.d == nzaVar) {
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
                nza nzaVar2 = zb1Var.F;
                if (nzaVar2 != null) {
                    nzaVar2.d();
                    zb1Var.F = null;
                    return;
                }
                return;
            case 4:
                b32 b32Var = (b32) obj;
                if (b32Var.R3 == nzaVar && (animatorSet = b32Var.y) != null && !animatorSet.isRunning()) {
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
                kt7 kt7Var = (kt7) obj;
                if (kt7Var.e) {
                    f = kt7Var.b;
                }
                kt7Var.a = f;
                kt7Var.e = false;
                kt7Var.g.x1();
                return;
            case 7:
                ob8 ob8Var = (ob8) obj;
                if (nzaVar == ob8Var.c) {
                    ob8Var.c = null;
                    return;
                }
                return;
            case 8:
                ((nl8) obj).E();
                return;
            case 9:
                bha bhaVar = (bha) obj;
                bhaVar.r = false;
                bhaVar.dismiss();
                return;
            case 10:
                dha dhaVar = (dha) obj;
                dhaVar.s = false;
                dhaVar.r = false;
                if (!z) {
                    nzaVar.d();
                }
                if (nzaVar == dhaVar.f) {
                    dhaVar.f = null;
                    return;
                }
                return;
            case 11:
                una unaVar = (una) obj;
                unaVar.v1.setVisibility(8);
                unaVar.q2.setVisibility(8);
                sna snaVar = unaVar.C1;
                snaVar.f = null;
                snaVar.f();
                unaVar.s2 = null;
                unaVar.D2 = false;
                return;
            case 12:
                una unaVar2 = ((bna) obj).d;
                unaVar2.w1.setVisibility(8);
                unaVar2.x1.setVisibility(8);
                unaVar2.p2.setVisibility(8);
                unaVar2.s2 = null;
                return;
            case 13:
                ((xna) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((q2d) obj).f(z, f);
                return;
            default:
                v4d v4dVar = (v4d) obj;
                v4dVar.b0 = null;
                v4dVar.c0 = 1.0f;
                v4dVar.H0();
                return;
        }
    }
}
