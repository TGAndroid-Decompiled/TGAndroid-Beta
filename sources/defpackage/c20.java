package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.p;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class c20 implements mxb {
    public final byte a;
    public final Object b;

    public c20(Object obj, byte b) {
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
                ((q30) obj).z0();
                return;
            case 1:
                nh3 nh3Var = ((i81) obj).a0;
                if (nh3Var != null) {
                    nh3Var.o0(nwb.x0(null, nwb.h5, false));
                    return;
                }
                return;
            case 2:
                ((kw1) obj).xb();
                return;
            case 3:
                ((l62) obj).e0();
                return;
            case 4:
                ((df2) obj).h.f();
                return;
            case 5:
                p pVar = (p) obj;
                t7 t7Var = pVar.J;
                t7Var.setIconColor(nwb.w0(nwb.G6, pVar.e0));
                nwb.C1(nwb.w0(nwb.I5, pVar.e0), t7Var.getBackground());
                t7Var.O(nwb.w0(nwb.E8, pVar.e0), false);
                t7Var.O(nwb.w0(nwb.F8, pVar.e0), true);
                t7Var.I(nwb.w0(nwb.G8, pVar.e0));
                return;
            case 6:
                bm3 bm3Var = (bm3) obj;
                il3 il3Var = bm3Var.D0;
                if (il3Var != null) {
                    s6 actionMode = il3Var.getActionMode();
                    if (actionMode != null) {
                        lxb.h(nwb.w8, bm3Var.getResourceProvider(), actionMode);
                    }
                    t7 speedItem = bm3Var.D0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(bm3Var.getThemedColor(nwb.y8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((p65) obj).x0();
                return;
            case 8:
                ((mx5) obj).a0(true);
                return;
            case 9:
                ((nn6) obj).Q1();
                return;
            case 10:
                ((aq6) obj).d0();
                return;
            case 11:
                ((zc7) obj).c0();
                return;
            case 12:
                ((bc8) obj).J0();
                return;
            case 13:
                ((wq8) obj).C0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).z0();
                return;
            case 15:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).Q3();
                return;
            case 16:
                ((sc9) obj).b.f();
                return;
            case 17:
                h5a h5aVar = ((il3) obj).A0;
                if (h5aVar != null) {
                    h5aVar.setTextColor(nwb.x0(null, nwb.y8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((hab) obj).s0();
                return;
            case 20:
                ((fdb) obj).M0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof ns) {
                        ((ns) childAt).getAdapter().f();
                    } else if (childAt instanceof eb8) {
                        ((eb8) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View Q = themeActivity.b.Q(i2);
                    if (Q instanceof ns) {
                        ((ns) Q).getAdapter().f();
                    } else if (Q instanceof eb8) {
                        ((eb8) Q).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View X = themeActivity.b.X(i3);
                    if (X instanceof ns) {
                        ((ns) X).getAdapter().f();
                    } else if (X instanceof eb8) {
                        ((eb8) X).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View P = themeActivity.b.P(i4);
                    if (P instanceof ns) {
                        ((ns) P).getAdapter().f();
                    } else if (P instanceof eb8) {
                        ((eb8) P).updateColors();
                    }
                }
                return;
            case 22:
                ((dzb) obj).S0();
                return;
            case 23:
                ((p5c) obj).Z();
                return;
            default:
                ((pec) obj).d();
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
