package defpackage;

import android.animation.AnimatorSet;
public final class cz0 implements jz3 {
    public final byte a;
    public final Object b;

    public cz0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(h8b h8bVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((rp) obj).e();
                return;
            case 1:
                u51 u51Var = (u51) obj;
                if (u51Var.d == h8bVar) {
                    u51Var.d = null;
                    return;
                }
                return;
            case 2:
                j41 j41Var = (j41) obj;
                if (!z) {
                    j41Var.run();
                    return;
                }
                return;
            case 3:
                nd1 nd1Var = (nd1) obj;
                h8b h8bVar2 = nd1Var.I;
                if (h8bVar2 != null) {
                    h8bVar2.d();
                    nd1Var.I = null;
                    return;
                }
                return;
            case 4:
                y42 y42Var = (y42) obj;
                if (y42Var.U3 == h8bVar && (animatorSet = y42Var.y) != null && !animatorSet.isRunning()) {
                    hr1 hr1Var = y42Var.W3;
                    y42Var.W3 = null;
                    if (hr1Var != null) {
                        hr1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                r72 r72Var = (r72) obj;
                r72Var.A0 = null;
                r72Var.B0 = 1.0f;
                r72Var.B0();
                return;
            case 6:
                l08 l08Var = (l08) obj;
                if (l08Var.e) {
                    f = l08Var.b;
                }
                l08Var.a = f;
                l08Var.e = false;
                l08Var.g.C1();
                return;
            case 7:
                si8 si8Var = (si8) obj;
                if (h8bVar == si8Var.c) {
                    si8Var.c = null;
                    return;
                }
                return;
            case 8:
                ((rs8) obj).E();
                return;
            case 9:
                opa opaVar = (opa) obj;
                opaVar.r = false;
                opaVar.dismiss();
                return;
            case 10:
                qpa qpaVar = (qpa) obj;
                qpaVar.s = false;
                qpaVar.r = false;
                if (!z) {
                    h8bVar.d();
                }
                if (h8bVar == qpaVar.f) {
                    qpaVar.f = null;
                    return;
                }
                return;
            case 11:
                jwa jwaVar = (jwa) obj;
                jwaVar.y1.setVisibility(8);
                jwaVar.t2.setVisibility(8);
                hwa hwaVar = jwaVar.F1;
                hwaVar.f = null;
                hwaVar.f();
                jwaVar.v2 = null;
                jwaVar.G2 = false;
                return;
            case 12:
                jwa jwaVar2 = ((rva) obj).d;
                jwaVar2.z1.setVisibility(8);
                jwaVar2.A1.setVisibility(8);
                jwaVar2.s2.setVisibility(8);
                jwaVar2.v2 = null;
                return;
            case 13:
                ((mwa) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((ded) obj).f(z, f);
                return;
            default:
                kgd kgdVar = (kgd) obj;
                kgdVar.e0 = null;
                kgdVar.f0 = 1.0f;
                kgdVar.O0();
                return;
        }
    }
}
