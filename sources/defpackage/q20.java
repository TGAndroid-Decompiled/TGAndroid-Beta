package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.q;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class q20 implements cwe {
    public final byte a;
    public final Object b;

    public q20(Object obj, byte b) {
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
                ((e40) obj).z0();
                return;
            case 1:
                xg3 xg3Var = ((h81) obj).d0;
                if (xg3Var != null) {
                    xg3Var.o0(ave.v0(null, ave.b5, false));
                    return;
                }
                return;
            case 2:
                ((wu1) obj).Ib();
                return;
            case 3:
                ((x42) obj).e0();
                return;
            case 4:
                ((qd2) obj).h.f();
                return;
            case 5:
                q qVar = (q) obj;
                t7 t7Var = qVar.M;
                t7Var.setIconColor(ave.u0(ave.A6, qVar.h0));
                ave.B1(ave.u0(ave.C5, qVar.h0), t7Var.getBackground());
                t7Var.P(ave.u0(ave.y8, qVar.h0), false);
                t7Var.P(ave.u0(ave.z8, qVar.h0), true);
                t7Var.J(ave.u0(ave.A8, qVar.h0));
                return;
            case 6:
                jl3 jl3Var = (jl3) obj;
                sk3 sk3Var = jl3Var.G0;
                if (sk3Var != null) {
                    t6 actionMode = sk3Var.getActionMode();
                    if (actionMode != null) {
                        bwe.h(ave.q8, jl3Var.getResourceProvider(), actionMode);
                    }
                    t7 speedItem = jl3Var.G0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(jl3Var.getThemedColor(ave.s8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((e65) obj).E0();
                return;
            case 8:
                ((pv5) obj).f0(true);
                return;
            case 9:
                ((tl6) obj).g2();
                return;
            case 10:
                ((zn6) obj).k0();
                return;
            case 11:
                ((da7) obj).j0();
                return;
            case 12:
                ((w98) obj).R0();
                return;
            case 13:
                ((do8) obj).C0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).H0();
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).d4();
                return;
            case 16:
                ((g99) obj).b.f();
                return;
            case 17:
                i1a i1aVar = ((sk3) obj).D0;
                if (i1aVar != null) {
                    i1aVar.setTextColor(ave.v0(null, ave.s8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((t4b) obj).z0();
                return;
            case 20:
                ((l7b) obj).N0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof ct) {
                        ((ct) childAt).getAdapter().f();
                    } else if (childAt instanceof b98) {
                        ((b98) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View S = themeActivity.b.S(i2);
                    if (S instanceof ct) {
                        ((ct) S).getAdapter().f();
                    } else if (S instanceof b98) {
                        ((b98) S).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View Z = themeActivity.b.Z(i3);
                    if (Z instanceof ct) {
                        ((ct) Z).getAdapter().f();
                    } else if (Z instanceof b98) {
                        ((b98) Z).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View R = themeActivity.b.R(i4);
                    if (R instanceof ct) {
                        ((ct) R).getAdapter().f();
                    } else if (R instanceof b98) {
                        ((b98) R).updateColors();
                    }
                }
                return;
            case 22:
                ((kxe) obj).a1();
                return;
            case 23:
                ((a4f) obj).e0();
                return;
            default:
                ((edf) obj).d();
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
