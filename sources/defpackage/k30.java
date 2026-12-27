package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.q;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class k30 implements rsd {
    public final byte a;
    public final Object b;

    public k30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(float f) {
        byte b = this.a;
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((y40) obj).A0();
                return;
            case 1:
                kl3 kl3Var = ((x91) obj).d0;
                if (kl3Var != null) {
                    kl3Var.p0(ord.v0(null, ord.b5, false));
                    return;
                }
                return;
            case 2:
                ((rx1) obj).Ib();
                return;
            case 3:
                ((a82) obj).f0();
                return;
            case 4:
                ((ih2) obj).h.f();
                return;
            case 5:
                q qVar = (q) obj;
                t7 t7Var = qVar.M;
                t7Var.setIconColor(ord.u0(ord.A6, qVar.h0));
                ord.B1(ord.u0(ord.C5, qVar.h0), t7Var.getBackground());
                t7Var.O(ord.u0(ord.y8, qVar.h0), false);
                t7Var.O(ord.u0(ord.z8, qVar.h0), true);
                t7Var.I(ord.u0(ord.A8, qVar.h0));
                return;
            case 6:
                zp3 zp3Var = (zp3) obj;
                gp3 gp3Var = zp3Var.G0;
                if (gp3Var != null) {
                    s6 actionMode = gp3Var.getActionMode();
                    if (actionMode != null) {
                        qsd.h(ord.q8, zp3Var.getResourceProvider(), actionMode);
                    }
                    t7 speedItem = zp3Var.G0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(zp3Var.getThemedColor(ord.s8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((bd5) obj).F0();
                return;
            case 8:
                ((o46) obj).i0(true);
                return;
            case 9:
                ((xu6) obj).g2();
                return;
            case 10:
                ((jx6) obj).l0();
                return;
            case 11:
                ((gk7) obj).k0();
                return;
            case 12:
                ((yk8) obj).R0();
                return;
            case 13:
                ((sz8) obj).D0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).H0();
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).d4();
                return;
            case 16:
                ((am9) obj).b.f();
                return;
            case 17:
                hfa hfaVar = ((gp3) obj).D0;
                if (hfaVar != null) {
                    hfaVar.setTextColor(ord.v0(null, ord.s8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((elb) obj).A0();
                return;
            case 20:
                ((bob) obj).N0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof ot) {
                        ((ot) childAt).getAdapter().f();
                    } else if (childAt instanceof ck8) {
                        ((ck8) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View S = themeActivity.b.S(i2);
                    if (S instanceof ot) {
                        ((ot) S).getAdapter().f();
                    } else if (S instanceof ck8) {
                        ((ck8) S).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View Z = themeActivity.b.Z(i3);
                    if (Z instanceof ot) {
                        ((ot) Z).getAdapter().f();
                    } else if (Z instanceof ck8) {
                        ((ck8) Z).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View R = themeActivity.b.R(i4);
                    if (R instanceof ot) {
                        ((ot) R).getAdapter().f();
                    } else if (R instanceof ck8) {
                        ((ck8) R).updateColors();
                    }
                }
                return;
            case 22:
                ((jud) obj).a1();
                return;
            case 23:
                ((d1e) obj).h0();
                return;
            default:
                ((nae) obj).d();
                return;
        }
    }

    private final void A(float f) {
    }

    private final void c(float f) {
    }

    private final void d(float f) {
    }

    private final void e(float f) {
    }

    private final void f(float f) {
    }

    private final void g(float f) {
    }

    private final void h(float f) {
    }

    private final void i(float f) {
    }

    private final void j(float f) {
    }

    private final void k(float f) {
    }

    private final void l(float f) {
    }

    private final void m(float f) {
    }

    private final void n(float f) {
    }

    private final void o(float f) {
    }

    private final void p(float f) {
    }

    private final void q(float f) {
    }

    private final void r(float f) {
    }

    private final void s(float f) {
    }

    private final void t(float f) {
    }

    private final void u(float f) {
    }

    private final void v(float f) {
    }

    private final void w(float f) {
    }

    private final void x(float f) {
    }

    private final void y(float f) {
    }

    private final void z(float f) {
    }
}
