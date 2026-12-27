package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class i00 implements m41 {
    public final byte a;
    public final Object b;

    public i00(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean a() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                return true;
            case 7:
                return false;
        }
    }

    @Override
    public final void b(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                return;
            case 5:
                gc1 gc1Var = (gc1) obj;
                gc1Var.U = Math.max(0.0f, (f - gc1Var.V) - gc1Var.T);
                gc1Var.j0();
                return;
            case 6:
            case 7:
                return;
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.n0 = Math.max(0.0f, (f - contactsActivity.o0) - contactsActivity.m0);
                contactsActivity.l0();
                return;
            case 9:
                return;
            case 10:
                zp3 zp3Var = (zp3) obj;
                UndoView undoView = zp3Var.C0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    zp3Var.z1 = Math.max(0.0f, (f - zp3Var.p4) - zp3Var.s4);
                    zp3Var.C5();
                    return;
                }
                return;
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                return;
        }
    }

    @Override
    public final void c(q51 q51Var) {
        bn8 bn8Var;
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return;
            case 16:
                if (q51Var.a == 2 && (bn8Var = ((mm8) this.b).y.u1) != null) {
                    ewb ewbVar = ((vvb) bn8Var).d;
                    ewbVar.b1 = false;
                    ewbVar.U();
                    return;
                }
                return;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                return;
        }
    }

    @Override
    public final boolean d() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                return true;
            case 19:
                if (((ProfileActivity) this.b).H5 == null) {
                    return true;
                }
                return false;
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                return true;
        }
    }

    @Override
    public final int e(int i) {
        int i2;
        int i3;
        yt8 yt8Var;
        int M;
        float f;
        int[] iArr;
        int[] iArr2;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 0;
            case 1:
                return ((m40) obj).e.w1.getHeight();
            case 2:
                hy0 hy0Var = (hy0) obj;
                if (!(hy0Var.getParent() instanceof m52)) {
                    return 0;
                }
                m52 m52Var = (m52) hy0Var.getParent();
                return (int) ((m52Var.getSwipeOffsetY() + m52Var.getOffsetY()) - m52Var.getTopActionBarOffsetY());
            case 3:
                return ((uz0) obj).L.J();
            case 4:
                return 0;
            case 5:
                gc1 gc1Var = (gc1) obj;
                i2 = gc1Var.V;
                i3 = gc1Var.T;
                break;
            case 6:
                return ((uk1) obj).S.getMeasuredHeight();
            case 7:
                rx1 rx1Var = (rx1) obj;
                d00 d00Var = rx1Var.w;
                if (i == 1) {
                    return 0;
                }
                if (i == 1313167187 && rx1Var.h1 != null) {
                    return Math.round(d00Var.d() + an.M(59.0f));
                }
                return Math.round(rx1Var.Y.getInputBubbleHeight() + an.M(16.0f) + rx1Var.C7(i5e.c) + d00Var.d());
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.o0;
                i3 = contactsActivity.m0;
                break;
            case 9:
                return (int) ((x93) ((pga) obj).c).v;
            case 10:
                zp3 zp3Var = (zp3) obj;
                if (zp3Var.d3 != 0) {
                    return an.M(60.0f) + zp3Var.p4;
                }
                return zp3Var.M2();
            case 11:
                z71 z71Var = (z71) obj;
                if (z71Var.getVisibility() != 0) {
                    return 0;
                }
                return an.M(14.0f) + z71Var.getHeight();
            case 12:
                return 0;
            case 13:
                i3 = ((lw6) obj).S;
                i2 = an.M(64.0f);
                break;
            case 14:
                i3 = xz6.h0((xz6) obj).d;
                i2 = an.M(72.0f);
                break;
            case 15:
                y08 y08Var = (y08) obj;
                int i5 = y08Var.K;
                if (y08Var.P0() != 0) {
                    i4 = 60;
                }
                return an.M(i4 + 72) + i5;
            case 16:
                if (((mm8) obj).y.b2) {
                    return 0;
                }
                return an.M(64.0f);
            case 17:
                PhotoViewer photoViewer = ((ut8) obj).i0;
                if (photoViewer.T4) {
                    hs8 hs8Var = photoViewer.Y1;
                    if (hs8Var != null) {
                        i4 = hs8Var.P.l;
                        if (hs8Var.getVisibility() == 0 && ((yt8Var = photoViewer.d) == null || !yt8Var.z())) {
                            i4 = de9.v(12.0f, photoViewer.Y1.getEditTextHeight(), i4);
                        }
                    }
                    dr0 dr0Var = photoViewer.T0;
                    if (dr0Var != null && dr0Var.getVisibility() == 0) {
                        hs8 hs8Var2 = photoViewer.Y1;
                        if (hs8Var2 == null || !hs8Var2.P.c()) {
                            return i4 + photoViewer.T0.getHeight();
                        }
                        return i4;
                    }
                    return i4;
                }
                b6 b6Var = photoViewer.m0;
                if (b6Var != null && b6Var.getVisibility() == 0) {
                    i4 = (int) ((photoViewer.m0.getAlpha() * photoViewer.m0.getHeight()) + 0.0f);
                }
                yp5 yp5Var = photoViewer.p1;
                if (yp5Var != null && yp5Var.c()) {
                    if (an.S1() || photoViewer.i0.getMeasuredHeight() > photoViewer.i0.getMeasuredWidth()) {
                        return (int) ((photoViewer.p1.getAlpha() * photoViewer.p1.getHeight()) + i4);
                    }
                    return i4;
                }
                return i4;
            case 18:
                return ((PremiumPreviewFragment) obj).s0.d;
            case 19:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (profileActivity.H5 == null) {
                    M = profileActivity.e7 + profileActivity.d7;
                } else {
                    M = ((int) (((an.M(52.0f) - profileActivity.H5.getTranslationY()) - (((1.0f - profileActivity.I5[1].getAlpha()) * an.M(72.0f)) * profileActivity.R.c0(9, false))) - (((1.0f - profileActivity.I5[0].getAlpha()) * an.M(72.0f)) * profileActivity.R.c0(8, true)))) + profileActivity.e7 + profileActivity.d7;
                }
                a79 a79Var = profileActivity.R;
                if (a79Var != null && a79Var.O != null) {
                    f = a79Var.c0(14, false);
                } else {
                    f = 0.0f;
                }
                if (f > 0.0f) {
                    uya uyaVar = profileActivity.R.O;
                    View view = profileActivity.fragmentView;
                    FrameLayout frameLayout = uyaVar.r;
                    if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                        view.getLocationInWindow(new int[2]);
                        frameLayout.getLocationInWindow(new int[2]);
                        i4 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + iArr[1]) - iArr2[1])));
                    }
                    return an.Y1(Math.min(1.0f, f), M, Math.max(M, i4));
                }
                return M;
            case 20:
                return ((ema) obj).r.getPaddingBottom();
            case 21:
                fdb fdbVar = (fdb) obj;
                return an.M(10.0f) + ((fdbVar.getHeight() - fdbVar.getPaddingBottom()) - fdbVar.K.getTop());
            case 22:
                return 0;
            case 23:
                FrameLayout frameLayout2 = ((bob) obj).u1;
                if (frameLayout2 == null) {
                    return 0;
                }
                return frameLayout2.getHeight();
            case 24:
                i3 = ((lvb) obj).g1.getEditTextHeight();
                i2 = an.M(12.0f);
                break;
            default:
                u3e u3eVar = (u3e) obj;
                k79 k79Var = u3eVar.s0;
                if (k79Var == null || k79Var.getVisibility() != 0) {
                    return 0;
                }
                return u3eVar.s0.getMeasuredHeight();
        }
        return i2 + i3;
    }

    @Override
    public final boolean f(int i) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                return false;
            case 4:
                if (((d10) this.b) != null) {
                    return true;
                }
                return false;
            case 16:
                if (i == 1 || i == 2 || i == 3) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void g(q51 q51Var) {
        jo0 c;
        bn8 bn8Var;
        byte b = this.a;
        float f = 16.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return;
            case 7:
                u41 u41Var = q51Var.e;
                rx1 rx1Var = (rx1) obj;
                eo0 c2 = rx1Var.P.c(u41Var, null, true);
                boolean z = q51Var.l;
                px1 px1Var = rx1Var.Na;
                if (z) {
                    c = new jo0(px1Var);
                    c.e = new lo0((byte) 27);
                    c.f(536870911, 536870911);
                    c.e(536870911, 536870911);
                    float O = an.O(0.66f);
                    float O2 = an.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.d(536870912, 536870912);
                    c.n = an.M(6.0f);
                    c.r = an.M(2.0f);
                } else {
                    c = r1g.c(px1Var);
                }
                c2.q(c);
                if (q51Var.l) {
                    f = 24.0f;
                }
                c2.s(an.M(f));
                u41Var.setCustomBackground(c2);
                return;
            case 8:
            case 9:
                return;
            case 10:
                UndoView[] undoViewArr = ((zp3) obj).C0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    return;
                }
                return;
            case 11:
                return;
            case 12:
                u41 u41Var2 = q51Var.e;
                g75 g75Var = (g75) obj;
                eo0 c3 = g75Var.n1.c(u41Var2, null, true);
                c3.q(r1g.c(g75Var.K0));
                c3.s(an.M(16.0f));
                u41Var2.setCustomBackground(c3);
                return;
            case 13:
            case 14:
            case 15:
                return;
            case 16:
                if (q51Var.a == 2 && (bn8Var = ((mm8) obj).y.u1) != null) {
                    ewb ewbVar = ((vvb) bn8Var).d;
                    ewbVar.b1 = true;
                    ewbVar.U();
                    return;
                }
                return;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                return;
        }
    }

    @Override
    public final int h(int i) {
        a aVar;
        int max;
        int max2;
        a aVar2;
        a aVar3;
        int i2;
        int i3;
        int i4;
        PhotoViewer photoViewer;
        byte b = this.a;
        Object obj = this.b;
        int i5 = 0;
        switch (b) {
            case 0:
                return ((j00) obj).w.W.c;
            case 1:
            case 2:
                return 0;
            case 3:
                return an.m;
            case 4:
                if (((d10) obj) != null) {
                    return 0;
                }
                return an.m;
            case 5:
            case 6:
                return 0;
            case 7:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + an.m;
                rx1 rx1Var = (rx1) obj;
                aVar = ((e) rx1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) rx1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) rx1Var).actionBar;
                    i5 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i5);
                max2 = (int) Math.max(0.0f, rx1Var.Z9);
                break;
            case 8:
            case 9:
                return 0;
            case 10:
                zp3 zp3Var = (zp3) obj;
                if (zp3.A0(zp3Var) != null) {
                    i2 = zp3.B0(zp3Var).getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                np3 np3Var = zp3Var.D0;
                if (np3Var != null && np3Var.getVisibility() == 0) {
                    i3 = zp3Var.D0.getMeasuredHeight();
                } else {
                    i3 = 0;
                }
                int i6 = i2 + i3;
                cq3 cq3Var = zp3Var.O1;
                if (cq3Var != null) {
                    i4 = cq3Var.getHeight();
                } else {
                    i4 = 0;
                }
                int i7 = i6 + i4;
                oo3 oo3Var = zp3Var.I0;
                if (oo3Var != null && zp3Var.K0) {
                    i5 = (int) ((1.0f - oo3Var.getCollapsedProgress()) * an.M(81.0f));
                }
                return an.M(48.0f) + i7 + i5;
            case 11:
                return 0;
            case 12:
                return an.m;
            case 13:
            case 14:
            case 15:
                return 0;
            case 16:
                return an.M(58.0f);
            case 17:
                return a.getCurrentActionBarHeight() + an.m + ((int) (((ut8) obj).i0.Z1.getAlpha() * photoViewer.Z1.getEditTextHeight()));
            case 18:
                return 0;
            case 19:
                max2 = an.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 20:
            case 21:
                return 0;
            case 22:
                return (int) (((l65) obj).b + an.M(58.0f));
            case 23:
            case 24:
            default:
                return 0;
        }
        return max + max2;
    }

    private final void A(float f) {
    }

    private final void B(float f) {
    }

    private final void C(float f) {
    }

    private final void D(float f) {
    }

    private final void E(float f) {
    }

    private final void F(q51 q51Var) {
    }

    private final void G(q51 q51Var) {
    }

    private final void H(q51 q51Var) {
    }

    private final void I(q51 q51Var) {
    }

    private final void J(q51 q51Var) {
    }

    private final void K(q51 q51Var) {
    }

    private final void L(q51 q51Var) {
    }

    private final void M(q51 q51Var) {
    }

    private final void N(q51 q51Var) {
    }

    private final void O(q51 q51Var) {
    }

    private final void P(q51 q51Var) {
    }

    private final void Q(q51 q51Var) {
    }

    private final void R(q51 q51Var) {
    }

    private final void S(q51 q51Var) {
    }

    private final void T(q51 q51Var) {
    }

    private final void U(q51 q51Var) {
    }

    private final void V(q51 q51Var) {
    }

    private final void W(q51 q51Var) {
    }

    private final void X(q51 q51Var) {
    }

    private final void Y(q51 q51Var) {
    }

    private final void Z(q51 q51Var) {
    }

    private final void a0(q51 q51Var) {
    }

    private final void b0(q51 q51Var) {
    }

    private final void c0(q51 q51Var) {
    }

    private final void d0(q51 q51Var) {
    }

    private final void e0(q51 q51Var) {
    }

    private final void f0(q51 q51Var) {
    }

    private final void g0(q51 q51Var) {
    }

    private final void h0(q51 q51Var) {
    }

    private final void i(float f) {
    }

    private final void i0(q51 q51Var) {
    }

    private final void j(float f) {
    }

    private final void j0(q51 q51Var) {
    }

    private final void k(float f) {
    }

    private final void k0(q51 q51Var) {
    }

    private final void l(float f) {
    }

    private final void l0(q51 q51Var) {
    }

    private final void m(float f) {
    }

    private final void m0(q51 q51Var) {
    }

    private final void n(float f) {
    }

    private final void n0(q51 q51Var) {
    }

    private final void o(float f) {
    }

    private final void o0(q51 q51Var) {
    }

    private final void p(float f) {
    }

    private final void p0(q51 q51Var) {
    }

    private final void q(float f) {
    }

    private final void q0(q51 q51Var) {
    }

    private final void r(float f) {
    }

    private final void r0(q51 q51Var) {
    }

    private final void s(float f) {
    }

    private final void s0(q51 q51Var) {
    }

    private final void t(float f) {
    }

    private final void t0(q51 q51Var) {
    }

    private final void u(float f) {
    }

    private final void u0(q51 q51Var) {
    }

    private final void v(float f) {
    }

    private final void v0(q51 q51Var) {
    }

    private final void w(float f) {
    }

    private final void w0(q51 q51Var) {
    }

    private final void x(float f) {
    }

    private final void x0(q51 q51Var) {
    }

    private final void y(float f) {
    }

    private final void y0(q51 q51Var) {
    }

    private final void z(float f) {
    }

    private final void z0(q51 q51Var) {
    }
}
