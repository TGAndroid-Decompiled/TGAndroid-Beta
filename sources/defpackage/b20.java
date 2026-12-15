package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.p;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class b20 implements fzb {
    public final byte a;
    public final Object b;

    public b20(Object obj, byte b) {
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
                ((p30) obj).z0();
                return;
            case 1:
                yh3 yh3Var = ((l81) obj).a0;
                if (yh3Var != null) {
                    yh3Var.o0(cyb.v0(null, cyb.b5, false));
                    return;
                }
                return;
            case 2:
                ((gw1) obj).ub();
                return;
            case 3:
                ((i62) obj).f0();
                return;
            case 4:
                ((lf2) obj).h.f();
                return;
            case 5:
                p pVar = (p) obj;
                t7 t7Var = pVar.J;
                t7Var.setIconColor(cyb.u0(cyb.A6, pVar.e0));
                cyb.A1(cyb.u0(cyb.C5, pVar.e0), t7Var.getBackground());
                t7Var.O(cyb.u0(cyb.y8, pVar.e0), false);
                t7Var.O(cyb.u0(cyb.z8, pVar.e0), true);
                t7Var.I(cyb.u0(cyb.A8, pVar.e0));
                return;
            case 6:
                om3 om3Var = (om3) obj;
                vl3 vl3Var = om3Var.D0;
                if (vl3Var != null) {
                    s6 actionMode = vl3Var.getActionMode();
                    if (actionMode != null) {
                        ezb.h(cyb.q8, om3Var.getResourceProvider(), actionMode);
                    }
                    t7 speedItem = om3Var.D0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(om3Var.getThemedColor(cyb.s8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((h75) obj).y0();
                return;
            case 8:
                ((iy5) obj).b0(true);
                return;
            case 9:
                ((ko6) obj).R1();
                return;
            case 10:
                ((vq6) obj).e0();
                return;
            case 11:
                ((ld7) obj).d0();
                return;
            case 12:
                ((xc8) obj).K0();
                return;
            case 13:
                ((pr8) obj).C0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).A0();
                return;
            case 15:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).R3();
                return;
            case 16:
                ((od9) obj).b.f();
                return;
            case 17:
                g6a g6aVar = ((vl3) obj).A0;
                if (g6aVar != null) {
                    g6aVar.setTextColor(cyb.v0(null, cyb.s8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((sbb) obj).t0();
                return;
            case 20:
                ((peb) obj).M0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof os) {
                        ((os) childAt).getAdapter().f();
                    } else if (childAt instanceof ac8) {
                        ((ac8) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View R = themeActivity.b.R(i2);
                    if (R instanceof os) {
                        ((os) R).getAdapter().f();
                    } else if (R instanceof ac8) {
                        ((ac8) R).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View Y = themeActivity.b.Y(i3);
                    if (Y instanceof os) {
                        ((os) Y).getAdapter().f();
                    } else if (Y instanceof ac8) {
                        ((ac8) Y).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View Q = themeActivity.b.Q(i4);
                    if (Q instanceof os) {
                        ((os) Q).getAdapter().f();
                    } else if (Q instanceof ac8) {
                        ((ac8) Q).updateColors();
                    }
                }
                return;
            case 22:
                ((w0c) obj).T0();
                return;
            case 23:
                ((j7c) obj).a0();
                return;
            default:
                ((kgc) obj).d();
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
