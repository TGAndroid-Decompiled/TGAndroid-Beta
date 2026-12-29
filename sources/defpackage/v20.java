package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.q;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class v20 implements bne {
    public final byte a;
    public final Object b;

    public v20(Object obj, byte b) {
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
                ((j40) obj).A0();
                return;
            case 1:
                oi3 oi3Var = ((t81) obj).d0;
                if (oi3Var != null) {
                    oi3Var.p0(yle.v0(null, yle.b5, false));
                    return;
                }
                return;
            case 2:
                ((yv1) obj).Ib();
                return;
            case 3:
                ((b62) obj).f0();
                return;
            case 4:
                ((af2) obj).h.f();
                return;
            case 5:
                q qVar = (q) obj;
                r7 r7Var = qVar.M;
                r7Var.setIconColor(yle.u0(yle.A6, qVar.h0));
                yle.B1(yle.u0(yle.C5, qVar.h0), r7Var.getBackground());
                r7Var.P(yle.u0(yle.y8, qVar.h0), false);
                r7Var.P(yle.u0(yle.z8, qVar.h0), true);
                r7Var.J(yle.u0(yle.A8, qVar.h0));
                return;
            case 6:
                an3 an3Var = (an3) obj;
                im3 im3Var = an3Var.G0;
                if (im3Var != null) {
                    r6 actionMode = im3Var.getActionMode();
                    if (actionMode != null) {
                        ane.h(yle.q8, an3Var.getResourceProvider(), actionMode);
                    }
                    r7 speedItem = an3Var.G0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(an3Var.getThemedColor(yle.s8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((z85) obj).F0();
                return;
            case 8:
                ((bz5) obj).i0(true);
                return;
            case 9:
                ((kp6) obj).g2();
                return;
            case 10:
                ((sr6) obj).l0();
                return;
            case 11:
                ((je7) obj).k0();
                return;
            case 12:
                ((ne8) obj).R0();
                return;
            case 13:
                ((at8) obj).D0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).H0();
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).d4();
                return;
            case 16:
                ((re9) obj).b.f();
                return;
            case 17:
                i7a i7aVar = ((im3) obj).D0;
                if (i7aVar != null) {
                    i7aVar.setTextColor(yle.v0(null, yle.s8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((sbb) obj).A0();
                return;
            case 20:
                ((meb) obj).N0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof at) {
                        ((at) childAt).getAdapter().f();
                    } else if (childAt instanceof qd8) {
                        ((qd8) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View S = themeActivity.b.S(i2);
                    if (S instanceof at) {
                        ((at) S).getAdapter().f();
                    } else if (S instanceof qd8) {
                        ((qd8) S).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View Z = themeActivity.b.Z(i3);
                    if (Z instanceof at) {
                        ((at) Z).getAdapter().f();
                    } else if (Z instanceof qd8) {
                        ((qd8) Z).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View R = themeActivity.b.R(i4);
                    if (R instanceof at) {
                        ((at) R).getAdapter().f();
                    } else if (R instanceof qd8) {
                        ((qd8) R).updateColors();
                    }
                }
                return;
            case 22:
                ((ooe) obj).a1();
                return;
            case 23:
                ((eve) obj).h0();
                return;
            default:
                ((y4f) obj).d();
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
