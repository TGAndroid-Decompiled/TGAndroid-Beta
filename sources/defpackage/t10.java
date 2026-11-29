package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.p;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class t10 implements bsb {
    public final byte a;
    public final Object b;

    public t10(Object obj, byte b) {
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
                ((i30) obj).F0();
                return;
            case 1:
                mg3 mg3Var = ((z71) obj).a0;
                if (mg3Var != null) {
                    mg3Var.t0(brb.w0(null, brb.h5, false));
                    return;
                }
                return;
            case 2:
                ((zv1) obj).xb();
                return;
            case 3:
                ((t52) obj).P();
                return;
            case 4:
                ((ke2) obj).h.f();
                return;
            case 5:
                p pVar = (p) obj;
                r7 r7Var = pVar.J;
                r7Var.setIconColor(brb.v0(brb.G6, pVar.e0));
                brb.A1(brb.v0(brb.I5, pVar.e0), r7Var.getBackground());
                r7Var.O(brb.v0(brb.E8, pVar.e0), false);
                r7Var.O(brb.v0(brb.F8, pVar.e0), true);
                r7Var.I(brb.v0(brb.G8, pVar.e0));
                return;
            case 6:
                bl3 bl3Var = (bl3) obj;
                hk3 hk3Var = bl3Var.D0;
                if (hk3Var != null) {
                    r6 actionMode = hk3Var.getActionMode();
                    if (actionMode != null) {
                        asb.h(brb.w8, bl3Var.getResourceProvider(), actionMode);
                    }
                    r7 speedItem = bl3Var.D0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(bl3Var.getThemedColor(brb.y8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((e35) obj).x0();
                return;
            case 8:
                ((tt5) obj).a0(true);
                return;
            case 9:
                ((rj6) obj).P1();
                return;
            case 10:
                ((cm6) obj).d0();
                return;
            case 11:
                ((a97) obj).c0();
                return;
            case 12:
                ((p68) obj).J0();
                return;
            case 13:
                ((gl8) obj).I0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).z0();
                return;
            case 15:
                RectF rectF = ProfileActivity.e7;
                ((ProfileActivity) obj).J3();
                return;
            case 16:
                ((c79) obj).b.f();
                return;
            case 17:
                e0a e0aVar = ((hk3) obj).A0;
                if (e0aVar != null) {
                    e0aVar.setTextColor(brb.w0(null, brb.y8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((q4b) obj).s0();
                return;
            case 20:
                ((p7b) obj).S0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof os) {
                        ((os) childAt).getAdapter().f();
                    } else if (childAt instanceof s58) {
                        ((s58) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View Q = themeActivity.b.Q(i2);
                    if (Q instanceof os) {
                        ((os) Q).getAdapter().f();
                    } else if (Q instanceof s58) {
                        ((s58) Q).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View X = themeActivity.b.X(i3);
                    if (X instanceof os) {
                        ((os) X).getAdapter().f();
                    } else if (X instanceof s58) {
                        ((s58) X).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View P = themeActivity.b.P(i4);
                    if (P instanceof os) {
                        ((os) P).getAdapter().f();
                    } else if (P instanceof s58) {
                        ((s58) P).updateColors();
                    }
                }
                return;
            case 22:
                ((stb) obj).S0();
                return;
            case 23:
                ((b0c) obj).Z();
                return;
            default:
                ((e9c) obj).d();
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
