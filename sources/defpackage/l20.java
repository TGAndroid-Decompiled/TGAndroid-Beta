package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.q;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class l20 implements n7c {
    public final byte a;
    public final Object b;

    public l20(Object obj, byte b) {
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
                ((z30) obj).y0();
                return;
            case 1:
                nk3 nk3Var = ((c91) obj).d0;
                if (nk3Var != null) {
                    nk3Var.n0(j6c.v0(null, j6c.b5, false));
                    return;
                }
                return;
            case 2:
                ((zw1) obj).Bb();
                return;
            case 3:
                ((k72) obj).e0();
                return;
            case 4:
                ((ng2) obj).h.f();
                return;
            case 5:
                q qVar = (q) obj;
                t7 t7Var = qVar.M;
                t7Var.setIconColor(j6c.u0(j6c.A6, qVar.h0));
                j6c.A1(j6c.u0(j6c.C5, qVar.h0), t7Var.getBackground());
                t7Var.O(j6c.u0(j6c.y8, qVar.h0), false);
                t7Var.O(j6c.u0(j6c.z8, qVar.h0), true);
                t7Var.I(j6c.u0(j6c.A8, qVar.h0));
                return;
            case 6:
                bp3 bp3Var = (bp3) obj;
                io3 io3Var = bp3Var.G0;
                if (io3Var != null) {
                    s6 actionMode = io3Var.getActionMode();
                    if (actionMode != null) {
                        m7c.h(j6c.q8, bp3Var.getResourceProvider(), actionMode);
                    }
                    t7 speedItem = bp3Var.G0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(bp3Var.getThemedColor(j6c.s8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((yb5) obj).F0();
                return;
            case 8:
                ((o36) obj).h0(true);
                return;
            case 9:
                ((ut6) obj).Y1();
                return;
            case 10:
                ((fw6) obj).k0();
                return;
            case 11:
                ((ej7) obj).j0();
                return;
            case 12:
                ((qj8) obj).R0();
                return;
            case 13:
                ((jy8) obj).C0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).H0();
                return;
            case 15:
                RectF rectF = ProfileActivity.v7;
                ((ProfileActivity) obj).Y3();
                return;
            case 16:
                ((mk9) obj).b.f();
                return;
            case 17:
                aea aeaVar = ((io3) obj).D0;
                if (aeaVar != null) {
                    aeaVar.setTextColor(j6c.v0(null, j6c.s8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((njb) obj).A0();
                return;
            case 20:
                ((lmb) obj).M0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof ps) {
                        ((ps) childAt).getAdapter().f();
                    } else if (childAt instanceof ui8) {
                        ((ui8) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View S = themeActivity.b.S(i2);
                    if (S instanceof ps) {
                        ((ps) S).getAdapter().f();
                    } else if (S instanceof ui8) {
                        ((ui8) S).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View Z = themeActivity.b.Z(i3);
                    if (Z instanceof ps) {
                        ((ps) Z).getAdapter().f();
                    } else if (Z instanceof ui8) {
                        ((ui8) Z).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View R = themeActivity.b.R(i4);
                    if (R instanceof ps) {
                        ((ps) R).getAdapter().f();
                    } else if (R instanceof ui8) {
                        ((ui8) R).updateColors();
                    }
                }
                return;
            case 22:
                ((f9c) obj).a1();
                return;
            case 23:
                ((ufc) obj).g0();
                return;
            default:
                ((epc) obj).d();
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
