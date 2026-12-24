package defpackage;

import android.animation.AnimatorSet;
public final class dz0 implements lz3 {
    public final byte a;
    public final Object b;

    public dz0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(g9b g9bVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((rp) obj).e();
                return;
            case 1:
                w51 w51Var = (w51) obj;
                if (w51Var.d == g9bVar) {
                    w51Var.d = null;
                    return;
                }
                return;
            case 2:
                l41 l41Var = (l41) obj;
                if (!z) {
                    l41Var.run();
                    return;
                }
                return;
            case 3:
                pd1 pd1Var = (pd1) obj;
                g9b g9bVar2 = pd1Var.I;
                if (g9bVar2 != null) {
                    g9bVar2.d();
                    pd1Var.I = null;
                    return;
                }
                return;
            case 4:
                a52 a52Var = (a52) obj;
                if (a52Var.U3 == g9bVar && (animatorSet = a52Var.y) != null && !animatorSet.isRunning()) {
                    jr1 jr1Var = a52Var.W3;
                    a52Var.W3 = null;
                    if (jr1Var != null) {
                        jr1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                t72 t72Var = (t72) obj;
                t72Var.A0 = null;
                t72Var.B0 = 1.0f;
                t72Var.B0();
                return;
            case 6:
                z08 z08Var = (z08) obj;
                if (z08Var.e) {
                    f = z08Var.b;
                }
                z08Var.a = f;
                z08Var.e = false;
                z08Var.g.C1();
                return;
            case 7:
                uj8 uj8Var = (uj8) obj;
                if (g9bVar == uj8Var.c) {
                    uj8Var.c = null;
                    return;
                }
                return;
            case 8:
                ((rt8) obj).E();
                return;
            case 9:
                oqa oqaVar = (oqa) obj;
                oqaVar.r = false;
                oqaVar.dismiss();
                return;
            case 10:
                qqa qqaVar = (qqa) obj;
                qqaVar.s = false;
                qqaVar.r = false;
                if (!z) {
                    g9bVar.d();
                }
                if (g9bVar == qqaVar.f) {
                    qqaVar.f = null;
                    return;
                }
                return;
            case 11:
                jxa jxaVar = (jxa) obj;
                jxaVar.y1.setVisibility(8);
                jxaVar.t2.setVisibility(8);
                hxa hxaVar = jxaVar.F1;
                hxaVar.f = null;
                hxaVar.f();
                jxaVar.v2 = null;
                jxaVar.G2 = false;
                return;
            case 12:
                jxa jxaVar2 = ((rwa) obj).d;
                jxaVar2.z1.setVisibility(8);
                jxaVar2.A1.setVisibility(8);
                jxaVar2.s2.setVisibility(8);
                jxaVar2.v2 = null;
                return;
            case 13:
                ((mxa) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((ofd) obj).f(z, f);
                return;
            default:
                thd thdVar = (thd) obj;
                thdVar.e0 = null;
                thdVar.f0 = 1.0f;
                thdVar.O0();
                return;
        }
    }
}
