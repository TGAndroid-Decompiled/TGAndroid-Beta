package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.p;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class t00 implements wsb {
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
                pf3 pf3Var = ((a71) obj).a0;
                if (pf3Var != null) {
                    pf3Var.t0(xrb.w0(null, xrb.h5, false));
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
                ((nd2) obj).h.f();
                return;
            case 5:
                p pVar = (p) obj;
                r7 r7Var = pVar.J;
                r7Var.setIconColor(xrb.v0(xrb.G6, pVar.e0));
                xrb.A1(xrb.v0(xrb.I5, pVar.e0), r7Var.getBackground());
                r7Var.O(xrb.v0(xrb.E8, pVar.e0), false);
                r7Var.O(xrb.v0(xrb.F8, pVar.e0), true);
                r7Var.I(xrb.v0(xrb.G8, pVar.e0));
                return;
            case 6:
                gk3 gk3Var = (gk3) obj;
                mj3 mj3Var = gk3Var.D0;
                if (mj3Var != null) {
                    r6 actionMode = mj3Var.getActionMode();
                    if (actionMode != null) {
                        vsb.h(xrb.w8, gk3Var.getResourceProvider(), actionMode);
                    }
                    r7 speedItem = gk3Var.D0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(gk3Var.getThemedColor(xrb.y8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((e35) obj).w0();
                return;
            case 8:
                ((bu5) obj).Z(true);
                return;
            case 9:
                ((ak6) obj).O1();
                return;
            case 10:
                ((lm6) obj).c0();
                return;
            case 11:
                ((i97) obj).b0();
                return;
            case 12:
                ((n78) obj).I0();
                return;
            case 13:
                ((gm8) obj).I0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).y0();
                return;
            case 15:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).F3();
                return;
            case 16:
                ((b89) obj).b.f();
                return;
            case 17:
                d1a d1aVar = ((mj3) obj).A0;
                if (d1aVar != null) {
                    d1aVar.setTextColor(xrb.w0(null, xrb.y8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((q5b) obj).r0();
                return;
            case 20:
                ((p8b) obj).S0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof or) {
                        ((or) childAt).getAdapter().f();
                    } else if (childAt instanceof q68) {
                        ((q68) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View Q = themeActivity.b.Q(i2);
                    if (Q instanceof or) {
                        ((or) Q).getAdapter().f();
                    } else if (Q instanceof q68) {
                        ((q68) Q).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View X = themeActivity.b.X(i3);
                    if (X instanceof or) {
                        ((or) X).getAdapter().f();
                    } else if (X instanceof q68) {
                        ((q68) X).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View P = themeActivity.b.P(i4);
                    if (P instanceof or) {
                        ((or) P).getAdapter().f();
                    } else if (P instanceof q68) {
                        ((q68) P).updateColors();
                    }
                }
                return;
            case 22:
                ((nub) obj).R0();
                return;
            case 23:
                ((y0c) obj).Y();
                return;
            default:
                ((aac) obj).d();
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
