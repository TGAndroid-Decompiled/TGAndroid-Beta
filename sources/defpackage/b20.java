package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.p;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class b20 implements ixb {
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
                ((p30) obj).z0();
                return;
            case 1:
                mh3 mh3Var = ((i81) obj).a0;
                if (mh3Var != null) {
                    mh3Var.o0(jwb.x0(null, jwb.h5, false));
                    return;
                }
                return;
            case 2:
                ((hw1) obj).yb();
                return;
            case 3:
                ((i62) obj).e0();
                return;
            case 4:
                ((cf2) obj).h.f();
                return;
            case 5:
                p pVar = (p) obj;
                t7 t7Var = pVar.J;
                t7Var.setIconColor(jwb.w0(jwb.G6, pVar.e0));
                jwb.C1(jwb.w0(jwb.I5, pVar.e0), t7Var.getBackground());
                t7Var.O(jwb.w0(jwb.E8, pVar.e0), false);
                t7Var.O(jwb.w0(jwb.F8, pVar.e0), true);
                t7Var.I(jwb.w0(jwb.G8, pVar.e0));
                return;
            case 6:
                am3 am3Var = (am3) obj;
                hl3 hl3Var = am3Var.D0;
                if (hl3Var != null) {
                    s6 actionMode = hl3Var.getActionMode();
                    if (actionMode != null) {
                        hxb.h(jwb.w8, am3Var.getResourceProvider(), actionMode);
                    }
                    t7 speedItem = am3Var.D0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(am3Var.getThemedColor(jwb.y8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((p65) obj).y0();
                return;
            case 8:
                ((kx5) obj).b0(true);
                return;
            case 9:
                ((nn6) obj).R1();
                return;
            case 10:
                ((zp6) obj).e0();
                return;
            case 11:
                ((nc7) obj).d0();
                return;
            case 12:
                ((sb8) obj).K0();
                return;
            case 13:
                ((mq8) obj).C0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).A0();
                return;
            case 15:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).R3();
                return;
            case 16:
                ((jc9) obj).b.f();
                return;
            case 17:
                z4a z4aVar = ((hl3) obj).A0;
                if (z4aVar != null) {
                    z4aVar.setTextColor(jwb.x0(null, jwb.y8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((cab) obj).t0();
                return;
            case 20:
                ((adb) obj).M0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof ns) {
                        ((ns) childAt).getAdapter().f();
                    } else if (childAt instanceof va8) {
                        ((va8) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View Q = themeActivity.b.Q(i2);
                    if (Q instanceof ns) {
                        ((ns) Q).getAdapter().f();
                    } else if (Q instanceof va8) {
                        ((va8) Q).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View X = themeActivity.b.X(i3);
                    if (X instanceof ns) {
                        ((ns) X).getAdapter().f();
                    } else if (X instanceof va8) {
                        ((va8) X).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View P = themeActivity.b.P(i4);
                    if (P instanceof ns) {
                        ((ns) P).getAdapter().f();
                    } else if (P instanceof va8) {
                        ((va8) P).updateColors();
                    }
                }
                return;
            case 22:
                ((zyb) obj).T0();
                return;
            case 23:
                ((j5c) obj).a0();
                return;
            default:
                ((kec) obj).d();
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
