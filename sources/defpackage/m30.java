package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.q;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class m30 implements o9c {
    public final byte a;
    public final Object b;

    public m30(Object obj, byte b) {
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
                ((a50) obj).A0();
                return;
            case 1:
                rl3 rl3Var = ((da1) obj).d0;
                if (rl3Var != null) {
                    rl3Var.o0(l8c.v0(null, l8c.b5, false));
                    return;
                }
                return;
            case 2:
                ((yx1) obj).Eb();
                return;
            case 3:
                ((h82) obj).e0();
                return;
            case 4:
                ((rh2) obj).h.f();
                return;
            case 5:
                q qVar = (q) obj;
                t7 t7Var = qVar.M;
                t7Var.setIconColor(l8c.u0(l8c.A6, qVar.h0));
                l8c.B1(l8c.u0(l8c.C5, qVar.h0), t7Var.getBackground());
                t7Var.O(l8c.u0(l8c.y8, qVar.h0), false);
                t7Var.O(l8c.u0(l8c.z8, qVar.h0), true);
                t7Var.I(l8c.u0(l8c.A8, qVar.h0));
                return;
            case 6:
                gq3 gq3Var = (gq3) obj;
                np3 np3Var = gq3Var.G0;
                if (np3Var != null) {
                    s6 actionMode = np3Var.getActionMode();
                    if (actionMode != null) {
                        n9c.h(l8c.q8, gq3Var.getResourceProvider(), actionMode);
                    }
                    t7 speedItem = gq3Var.G0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(gq3Var.getThemedColor(l8c.s8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((hd5) obj).F0();
                return;
            case 8:
                ((w46) obj).h0(true);
                return;
            case 9:
                ((ev6) obj).g2();
                return;
            case 10:
                ((qx6) obj).k0();
                return;
            case 11:
                ((qk7) obj).j0();
                return;
            case 12:
                ((dl8) obj).R0();
                return;
            case 13:
                ((wz8) obj).D0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).H0();
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).d4();
                return;
            case 16:
                ((gm9) obj).b.f();
                return;
            case 17:
                pfa pfaVar = ((np3) obj).D0;
                if (pfaVar != null) {
                    pfaVar.setTextColor(l8c.v0(null, l8c.s8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((llb) obj).A0();
                return;
            case 20:
                ((iob) obj).N0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof qt) {
                        ((qt) childAt).getAdapter().f();
                    } else if (childAt instanceof hk8) {
                        ((hk8) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View S = themeActivity.b.S(i2);
                    if (S instanceof qt) {
                        ((qt) S).getAdapter().f();
                    } else if (S instanceof hk8) {
                        ((hk8) S).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View Z = themeActivity.b.Z(i3);
                    if (Z instanceof qt) {
                        ((qt) Z).getAdapter().f();
                    } else if (Z instanceof hk8) {
                        ((hk8) Z).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View R = themeActivity.b.R(i4);
                    if (R instanceof qt) {
                        ((qt) R).getAdapter().f();
                    } else if (R instanceof hk8) {
                        ((hk8) R).updateColors();
                    }
                }
                return;
            case 22:
                ((hbc) obj).a1();
                return;
            case 23:
                ((aic) obj).g0();
                return;
            default:
                ((jrc) obj).d();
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
