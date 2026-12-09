package defpackage;

import android.animation.AnimatorSet;
public final class qx0 implements bv3 {
    public final byte a;
    public final Object b;

    public qx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(fya fyaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((po) obj).e();
                return;
            case 1:
                e41 e41Var = (e41) obj;
                if (e41Var.d == fyaVar) {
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
                fya fyaVar2 = wb1Var.F;
                if (fyaVar2 != null) {
                    fyaVar2.d();
                    wb1Var.F = null;
                    return;
                }
                return;
            case 4:
                f32 f32Var = (f32) obj;
                if (f32Var.R3 == fyaVar && (animatorSet = f32Var.y) != null && !animatorSet.isRunning()) {
                    yo1 yo1Var = f32Var.T3;
                    f32Var.T3 = null;
                    if (yo1Var != null) {
                        yo1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                y52 y52Var = (y52) obj;
                y52Var.x0 = null;
                y52Var.y0 = 1.0f;
                y52Var.A0();
                return;
            case 6:
                ws7 ws7Var = (ws7) obj;
                if (ws7Var.e) {
                    f = ws7Var.b;
                }
                ws7Var.a = f;
                ws7Var.e = false;
                ws7Var.g.w1();
                return;
            case 7:
                ra8 ra8Var = (ra8) obj;
                if (fyaVar == ra8Var.c) {
                    ra8Var.c = null;
                    return;
                }
                return;
            case 8:
                ((sk8) obj).E();
                return;
            case 9:
                aga agaVar = (aga) obj;
                agaVar.r = false;
                agaVar.dismiss();
                return;
            case 10:
                cga cgaVar = (cga) obj;
                cgaVar.s = false;
                cgaVar.r = false;
                if (!z) {
                    fyaVar.d();
                }
                if (fyaVar == cgaVar.f) {
                    cgaVar.f = null;
                    return;
                }
                return;
            case 11:
                nma nmaVar = (nma) obj;
                nmaVar.v1.setVisibility(8);
                nmaVar.q2.setVisibility(8);
                lma lmaVar = nmaVar.C1;
                lmaVar.f = null;
                lmaVar.f();
                nmaVar.s2 = null;
                nmaVar.D2 = false;
                return;
            case 12:
                nma nmaVar2 = ((ula) obj).d;
                nmaVar2.w1.setVisibility(8);
                nmaVar2.x1.setVisibility(8);
                nmaVar2.p2.setVisibility(8);
                nmaVar2.s2 = null;
                return;
            case 13:
                ((qma) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((v0d) obj).f(z, f);
                return;
            default:
                a3d a3dVar = (a3d) obj;
                a3dVar.b0 = null;
                a3dVar.c0 = 1.0f;
                a3dVar.G0();
                return;
        }
    }
}
