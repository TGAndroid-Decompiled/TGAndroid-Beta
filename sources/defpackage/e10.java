package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.p;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class e10 implements ytb {
    public final byte a;
    public final Object b;

    public e10(Object obj, byte b) {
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
                ((s20) obj).z0();
                return;
            case 1:
                ig3 ig3Var = ((l71) obj).a0;
                if (ig3Var != null) {
                    ig3Var.o0(zsb.w0(null, zsb.h5, false));
                    return;
                }
                return;
            case 2:
                ((ov1) obj).wb();
                return;
            case 3:
                ((p52) obj).e0();
                return;
            case 4:
                ((he2) obj).h.f();
                return;
            case 5:
                p pVar = (p) obj;
                r7 r7Var = pVar.J;
                r7Var.setIconColor(zsb.v0(zsb.G6, pVar.e0));
                zsb.A1(zsb.v0(zsb.I5, pVar.e0), r7Var.getBackground());
                r7Var.O(zsb.v0(zsb.E8, pVar.e0), false);
                r7Var.O(zsb.v0(zsb.F8, pVar.e0), true);
                r7Var.I(zsb.v0(zsb.G8, pVar.e0));
                return;
            case 6:
                yk3 yk3Var = (yk3) obj;
                fk3 fk3Var = yk3Var.D0;
                if (fk3Var != null) {
                    r6 actionMode = fk3Var.getActionMode();
                    if (actionMode != null) {
                        xtb.h(zsb.w8, yk3Var.getResourceProvider(), actionMode);
                    }
                    r7 speedItem = yk3Var.D0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(yk3Var.getThemedColor(zsb.y8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((b45) obj).w0();
                return;
            case 8:
                ((yu5) obj).Z(true);
                return;
            case 9:
                ((xk6) obj).O1();
                return;
            case 10:
                ((in6) obj).c0();
                return;
            case 11:
                ((ia7) obj).b0();
                return;
            case 12:
                ((n88) obj).I0();
                return;
            case 13:
                ((in8) obj).C0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).y0();
                return;
            case 15:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).F3();
                return;
            case 16:
                ((b99) obj).b.f();
                return;
            case 17:
                c2a c2aVar = ((fk3) obj).A0;
                if (c2aVar != null) {
                    c2aVar.setTextColor(zsb.w0(null, zsb.y8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((s6b) obj).r0();
                return;
            case 20:
                ((q9b) obj).M0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof nr) {
                        ((nr) childAt).getAdapter().f();
                    } else if (childAt instanceof q78) {
                        ((q78) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View Q = themeActivity.b.Q(i2);
                    if (Q instanceof nr) {
                        ((nr) Q).getAdapter().f();
                    } else if (Q instanceof q78) {
                        ((q78) Q).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View X = themeActivity.b.X(i3);
                    if (X instanceof nr) {
                        ((nr) X).getAdapter().f();
                    } else if (X instanceof q78) {
                        ((q78) X).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View P = themeActivity.b.P(i4);
                    if (P instanceof nr) {
                        ((nr) P).getAdapter().f();
                    } else if (P instanceof q78) {
                        ((q78) P).updateColors();
                    }
                }
                return;
            case 22:
                ((pvb) obj).R0();
                return;
            case 23:
                ((c2c) obj).Y();
                return;
            default:
                ((cbc) obj).d();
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
