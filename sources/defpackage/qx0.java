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
    public final void a(pza pzaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qo) obj).e();
                return;
            case 1:
                e41 e41Var = (e41) obj;
                if (e41Var.d == pzaVar) {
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
                pza pzaVar2 = zb1Var.F;
                if (pzaVar2 != null) {
                    pzaVar2.d();
                    zb1Var.F = null;
                    return;
                }
                return;
            case 4:
                b32 b32Var = (b32) obj;
                if (b32Var.R3 == pzaVar && (animatorSet = b32Var.y) != null && !animatorSet.isRunning()) {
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
                mt7 mt7Var = (mt7) obj;
                if (mt7Var.e) {
                    f = mt7Var.b;
                }
                mt7Var.a = f;
                mt7Var.e = false;
                mt7Var.g.x1();
                return;
            case 7:
                qb8 qb8Var = (qb8) obj;
                if (pzaVar == qb8Var.c) {
                    qb8Var.c = null;
                    return;
                }
                return;
            case 8:
                ((pl8) obj).E();
                return;
            case 9:
                dha dhaVar = (dha) obj;
                dhaVar.r = false;
                dhaVar.dismiss();
                return;
            case 10:
                fha fhaVar = (fha) obj;
                fhaVar.s = false;
                fhaVar.r = false;
                if (!z) {
                    pzaVar.d();
                }
                if (pzaVar == fhaVar.f) {
                    fhaVar.f = null;
                    return;
                }
                return;
            case 11:
                wna wnaVar = (wna) obj;
                wnaVar.v1.setVisibility(8);
                wnaVar.q2.setVisibility(8);
                una unaVar = wnaVar.C1;
                unaVar.f = null;
                unaVar.f();
                wnaVar.s2 = null;
                wnaVar.D2 = false;
                return;
            case 12:
                wna wnaVar2 = ((dna) obj).d;
                wnaVar2.w1.setVisibility(8);
                wnaVar2.x1.setVisibility(8);
                wnaVar2.p2.setVisibility(8);
                wnaVar2.s2 = null;
                return;
            case 13:
                ((zna) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((t2d) obj).f(z, f);
                return;
            default:
                x4d x4dVar = (x4d) obj;
                x4dVar.b0 = null;
                x4dVar.c0 = 1.0f;
                x4dVar.H0();
                return;
        }
    }
}
