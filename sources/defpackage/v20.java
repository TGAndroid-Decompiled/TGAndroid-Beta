package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.q;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class v20 implements dke {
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
                ni3 ni3Var = ((s81) obj).d0;
                if (ni3Var != null) {
                    ni3Var.p0(aje.v0(null, aje.b5, false));
                    return;
                }
                return;
            case 2:
                ((yv1) obj).Ib();
                return;
            case 3:
                ((a62) obj).f0();
                return;
            case 4:
                ((ze2) obj).h.f();
                return;
            case 5:
                q qVar = (q) obj;
                r7 r7Var = qVar.M;
                r7Var.setIconColor(aje.u0(aje.A6, qVar.h0));
                aje.B1(aje.u0(aje.C5, qVar.h0), r7Var.getBackground());
                r7Var.O(aje.u0(aje.y8, qVar.h0), false);
                r7Var.O(aje.u0(aje.z8, qVar.h0), true);
                r7Var.I(aje.u0(aje.A8, qVar.h0));
                return;
            case 6:
                zm3 zm3Var = (zm3) obj;
                hm3 hm3Var = zm3Var.G0;
                if (hm3Var != null) {
                    r6 actionMode = hm3Var.getActionMode();
                    if (actionMode != null) {
                        cke.h(aje.q8, zm3Var.getResourceProvider(), actionMode);
                    }
                    r7 speedItem = zm3Var.G0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(zm3Var.getThemedColor(aje.s8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((y85) obj).F0();
                return;
            case 8:
                ((az5) obj).i0(true);
                return;
            case 9:
                ((po6) obj).g2();
                return;
            case 10:
                ((xq6) obj).l0();
                return;
            case 11:
                ((dd7) obj).k0();
                return;
            case 12:
                ((uc8) obj).R0();
                return;
            case 13:
                ((ir8) obj).D0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).H0();
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).d4();
                return;
            case 16:
                ((zc9) obj).b.f();
                return;
            case 17:
                m5a m5aVar = ((hm3) obj).D0;
                if (m5aVar != null) {
                    m5aVar.setTextColor(aje.v0(null, aje.s8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((z9b) obj).A0();
                return;
            case 20:
                ((tcb) obj).N0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof at) {
                        ((at) childAt).getAdapter().f();
                    } else if (childAt instanceof wb8) {
                        ((wb8) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View S = themeActivity.b.S(i2);
                    if (S instanceof at) {
                        ((at) S).getAdapter().f();
                    } else if (S instanceof wb8) {
                        ((wb8) S).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View Z = themeActivity.b.Z(i3);
                    if (Z instanceof at) {
                        ((at) Z).getAdapter().f();
                    } else if (Z instanceof wb8) {
                        ((wb8) Z).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View R = themeActivity.b.R(i4);
                    if (R instanceof at) {
                        ((at) R).getAdapter().f();
                    } else if (R instanceof wb8) {
                        ((wb8) R).updateColors();
                    }
                }
                return;
            case 22:
                ((ple) obj).a1();
                return;
            case 23:
                ((dse) obj).h0();
                return;
            default:
                ((g1f) obj).d();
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
