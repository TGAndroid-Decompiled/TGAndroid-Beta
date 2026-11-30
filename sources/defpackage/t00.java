package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.p;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class t00 implements orb {
    public final byte a;
    public final Object b;

    public t00(Object obj, byte b) {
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
                ((i20) obj).F0();
                return;
            case 1:
                mf3 mf3Var = ((a71) obj).a0;
                if (mf3Var != null) {
                    mf3Var.s0(pqb.w0(null, pqb.h5, false));
                    return;
                }
                return;
            case 2:
                ((cv1) obj).wb();
                return;
            case 3:
                ((x42) obj).P();
                return;
            case 4:
                ((md2) obj).h.f();
                return;
            case 5:
                p pVar = (p) obj;
                r7 r7Var = pVar.J;
                r7Var.setIconColor(pqb.v0(pqb.G6, pVar.e0));
                pqb.A1(pqb.v0(pqb.I5, pVar.e0), r7Var.getBackground());
                r7Var.O(pqb.v0(pqb.E8, pVar.e0), false);
                r7Var.O(pqb.v0(pqb.F8, pVar.e0), true);
                r7Var.I(pqb.v0(pqb.G8, pVar.e0));
                return;
            case 6:
                dk3 dk3Var = (dk3) obj;
                kj3 kj3Var = dk3Var.D0;
                if (kj3Var != null) {
                    r6 actionMode = kj3Var.getActionMode();
                    if (actionMode != null) {
                        nrb.h(pqb.w8, dk3Var.getResourceProvider(), actionMode);
                    }
                    r7 speedItem = dk3Var.D0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(dk3Var.getThemedColor(pqb.y8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((j25) obj).w0();
                return;
            case 8:
                ((ys5) obj).Y(true);
                return;
            case 9:
                ((vi6) obj).O1();
                return;
            case 10:
                ((hl6) obj).b0();
                return;
            case 11:
                ((g87) obj).a0();
                return;
            case 12:
                ((g68) obj).I0();
                return;
            case 13:
                ((wk8) obj).I0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).y0();
                return;
            case 15:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).F3();
                return;
            case 16:
                ((v69) obj).b.f();
                return;
            case 17:
                wz9 wz9Var = ((kj3) obj).A0;
                if (wz9Var != null) {
                    wz9Var.setTextColor(pqb.w0(null, pqb.y8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((k4b) obj).q0();
                return;
            case 20:
                ((i7b) obj).S0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof or) {
                        ((or) childAt).getAdapter().f();
                    } else if (childAt instanceof j58) {
                        ((j58) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View Q = themeActivity.b.Q(i2);
                    if (Q instanceof or) {
                        ((or) Q).getAdapter().f();
                    } else if (Q instanceof j58) {
                        ((j58) Q).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View X = themeActivity.b.X(i3);
                    if (X instanceof or) {
                        ((or) X).getAdapter().f();
                    } else if (X instanceof j58) {
                        ((j58) X).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View P = themeActivity.b.P(i4);
                    if (P instanceof or) {
                        ((or) P).getAdapter().f();
                    } else if (P instanceof j58) {
                        ((j58) P).updateColors();
                    }
                }
                return;
            case 22:
                ((ftb) obj).R0();
                return;
            case 23:
                ((rzb) obj).X();
                return;
            default:
                ((t8c) obj).d();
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
