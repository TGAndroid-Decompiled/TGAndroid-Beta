package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.p;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class b20 implements s1c {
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
                ((p30) obj).A0();
                return;
            case 1:
                wh3 wh3Var = ((i81) obj).a0;
                if (wh3Var != null) {
                    wh3Var.p0(p0c.v0(null, p0c.b5, false));
                    return;
                }
                return;
            case 2:
                ((zv1) obj).wb();
                return;
            case 3:
                ((c62) obj).e0();
                return;
            case 4:
                ((lf2) obj).h.f();
                return;
            case 5:
                p pVar = (p) obj;
                t7 t7Var = pVar.J;
                t7Var.setIconColor(p0c.u0(p0c.A6, pVar.e0));
                p0c.A1(p0c.u0(p0c.C5, pVar.e0), t7Var.getBackground());
                t7Var.O(p0c.u0(p0c.y8, pVar.e0), false);
                t7Var.O(p0c.u0(p0c.z8, pVar.e0), true);
                t7Var.I(p0c.u0(p0c.A8, pVar.e0));
                return;
            case 6:
                om3 om3Var = (om3) obj;
                ul3 ul3Var = om3Var.D0;
                if (ul3Var != null) {
                    s6 actionMode = ul3Var.getActionMode();
                    if (actionMode != null) {
                        r1c.h(p0c.q8, om3Var.getResourceProvider(), actionMode);
                    }
                    t7 speedItem = om3Var.D0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(om3Var.getThemedColor(p0c.s8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((s75) obj).y0();
                return;
            case 8:
                ((wy5) obj).a0(true);
                return;
            case 9:
                ((cp6) obj).Z1();
                return;
            case 10:
                ((or6) obj).d0();
                return;
            case 11:
                ((pe7) obj).c0();
                return;
            case 12:
                ((oe8) obj).K0();
                return;
            case 13:
                ((it8) obj).D0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).A0();
                return;
            case 15:
                RectF rectF = ProfileActivity.g7;
                ((ProfileActivity) obj).T3();
                return;
            case 16:
                ((mf9) obj).b.f();
                return;
            case 17:
                f8a f8aVar = ((ul3) obj).A0;
                if (f8aVar != null) {
                    f8aVar.setTextColor(p0c.v0(null, p0c.s8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((pdb) obj).t0();
                return;
            case 20:
                ((ngb) obj).N0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof os) {
                        ((os) childAt).getAdapter().f();
                    } else if (childAt instanceof sd8) {
                        ((sd8) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View S = themeActivity.b.S(i2);
                    if (S instanceof os) {
                        ((os) S).getAdapter().f();
                    } else if (S instanceof sd8) {
                        ((sd8) S).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View Z = themeActivity.b.Z(i3);
                    if (Z instanceof os) {
                        ((os) Z).getAdapter().f();
                    } else if (Z instanceof sd8) {
                        ((sd8) Z).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View R = themeActivity.b.R(i4);
                    if (R instanceof os) {
                        ((os) R).getAdapter().f();
                    } else if (R instanceof sd8) {
                        ((sd8) R).updateColors();
                    }
                }
                return;
            case 22:
                ((k3c) obj).T0();
                return;
            case 23:
                ((cac) obj).Z();
                return;
            default:
                ((djc) obj).d();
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
