package defpackage;

import android.animation.AnimatorSet;
public final class mx0 implements rv3 {
    public final byte a;
    public final Object b;

    public mx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(l1b l1bVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qo) obj).e();
                return;
            case 1:
                b41 b41Var = (b41) obj;
                if (b41Var.d == l1bVar) {
                    b41Var.d = null;
                    return;
                }
                return;
            case 2:
                q21 q21Var = (q21) obj;
                if (!z) {
                    q21Var.run();
                    return;
                }
                return;
            case 3:
                wb1 wb1Var = (wb1) obj;
                l1b l1bVar2 = wb1Var.F;
                if (l1bVar2 != null) {
                    l1bVar2.d();
                    wb1Var.F = null;
                    return;
                }
                return;
            case 4:
                u22 u22Var = (u22) obj;
                if (u22Var.R3 == l1bVar && (animatorSet = u22Var.y) != null && !animatorSet.isRunning()) {
                    op1 op1Var = u22Var.T3;
                    u22Var.T3 = null;
                    if (op1Var != null) {
                        op1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                o52 o52Var = (o52) obj;
                o52Var.x0 = null;
                o52Var.y0 = 1.0f;
                o52Var.B0();
                return;
            case 6:
                pu7 pu7Var = (pu7) obj;
                if (pu7Var.e) {
                    f = pu7Var.b;
                }
                pu7Var.a = f;
                pu7Var.e = false;
                pu7Var.g.v1();
                return;
            case 7:
                fd8 fd8Var = (fd8) obj;
                if (l1bVar == fd8Var.c) {
                    fd8Var.c = null;
                    return;
                }
                return;
            case 8:
                ((fn8) obj).E();
                return;
            case 9:
                zia ziaVar = (zia) obj;
                ziaVar.r = false;
                ziaVar.dismiss();
                return;
            case 10:
                bja bjaVar = (bja) obj;
                bjaVar.s = false;
                bjaVar.r = false;
                if (!z) {
                    l1bVar.d();
                }
                if (l1bVar == bjaVar.f) {
                    bjaVar.f = null;
                    return;
                }
                return;
            case 11:
                tpa tpaVar = (tpa) obj;
                tpaVar.v1.setVisibility(8);
                tpaVar.q2.setVisibility(8);
                rpa rpaVar = tpaVar.C1;
                rpaVar.f = null;
                rpaVar.f();
                tpaVar.s2 = null;
                tpaVar.D2 = false;
                return;
            case 12:
                tpa tpaVar2 = ((bpa) obj).d;
                tpaVar2.w1.setVisibility(8);
                tpaVar2.x1.setVisibility(8);
                tpaVar2.p2.setVisibility(8);
                tpaVar2.s2 = null;
                return;
            case 13:
                ((wpa) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((y5d) obj).f(z, f);
                return;
            default:
                e8d e8dVar = (e8d) obj;
                e8dVar.b0 = null;
                e8dVar.c0 = 1.0f;
                e8dVar.H0();
                return;
        }
    }
}
