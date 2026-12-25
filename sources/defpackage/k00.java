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
public final class k00 implements q41 {
    public final byte a;
    public final Object b;

    public k00(Object obj, byte b) {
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
                kc1 kc1Var = (kc1) obj;
                kc1Var.U = Math.max(0.0f, (f - kc1Var.V) - kc1Var.T);
                kc1Var.i0();
                return;
            case 6:
            case 7:
                return;
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.n0 = Math.max(0.0f, (f - contactsActivity.o0) - contactsActivity.m0);
                contactsActivity.k0();
                return;
            case 9:
                return;
            case 10:
                eq3 eq3Var = (eq3) obj;
                UndoView undoView = eq3Var.C0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    eq3Var.z1 = Math.max(0.0f, (f - eq3Var.p4) - eq3Var.s4);
                    eq3Var.C5();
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
    public final void c(u51 u51Var) {
        fm8 fm8Var;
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
                if (u51Var.a == 2 && (fm8Var = ((ql8) this.b).y.u1) != null) {
                    nvb nvbVar = ((evb) fm8Var).d;
                    nvbVar.b1 = false;
                    nvbVar.U();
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
        ct8 ct8Var;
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
                return ((o40) obj).e.w1.getHeight();
            case 2:
                ly0 ly0Var = (ly0) obj;
                if (!(ly0Var.getParent() instanceof r52)) {
                    return 0;
                }
                r52 r52Var = (r52) ly0Var.getParent();
                return (int) ((r52Var.getSwipeOffsetY() + r52Var.getOffsetY()) - r52Var.getTopActionBarOffsetY());
            case 3:
                return ((yz0) obj).L.K();
            case 4:
                return 0;
            case 5:
                kc1 kc1Var = (kc1) obj;
                i2 = kc1Var.V;
                i3 = kc1Var.T;
                break;
            case 6:
                return ((yk1) obj).S.getMeasuredHeight();
            case 7:
                wx1 wx1Var = (wx1) obj;
                f00 f00Var = wx1Var.w;
                if (i == 1) {
                    return 0;
                }
                if (i == 1313167187 && wx1Var.h1 != null) {
                    return Math.round(f00Var.d() + cn.M(59.0f));
                }
                return Math.round(wx1Var.Y.getInputBubbleHeight() + cn.M(16.0f) + wx1Var.z7(ukc.c) + f00Var.d());
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.o0;
                i3 = contactsActivity.m0;
                break;
            case 9:
                return (int) ((ea3) ((xfa) obj).c).v;
            case 10:
                eq3 eq3Var = (eq3) obj;
                if (eq3Var.d3 != 0) {
                    return cn.M(60.0f) + eq3Var.p4;
                }
                return eq3Var.M2();
            case 11:
                d81 d81Var = (d81) obj;
                if (d81Var.getVisibility() != 0) {
                    return 0;
                }
                return cn.M(14.0f) + d81Var.getHeight();
            case 12:
                return 0;
            case 13:
                i3 = ((pw6) obj).S;
                i2 = cn.M(64.0f);
                break;
            case 14:
                i3 = qz6.g0((qz6) obj).d;
                i2 = cn.M(72.0f);
                break;
            case 15:
                o08 o08Var = (o08) obj;
                int i5 = o08Var.K;
                if (o08Var.P0() != 0) {
                    i4 = 60;
                }
                return cn.M(i4 + 72) + i5;
            case 16:
                if (((ql8) obj).y.b2) {
                    return 0;
                }
                return cn.M(64.0f);
            case 17:
                PhotoViewer photoViewer = ((ys8) obj).i0;
                if (photoViewer.T4) {
                    mr8 mr8Var = photoViewer.Y1;
                    if (mr8Var != null) {
                        i4 = mr8Var.P.l;
                        if (mr8Var.getVisibility() == 0 && ((ct8Var = photoViewer.d) == null || !ct8Var.z())) {
                            i4 = hd9.v(12.0f, photoViewer.Y1.getEditTextHeight(), i4);
                        }
                    }
                    hr0 hr0Var = photoViewer.T0;
                    if (hr0Var != null && hr0Var.getVisibility() == 0) {
                        mr8 mr8Var2 = photoViewer.Y1;
                        if (mr8Var2 == null || !mr8Var2.P.c()) {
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
                dq5 dq5Var = photoViewer.p1;
                if (dq5Var != null && dq5Var.c()) {
                    if (cn.S1() || photoViewer.i0.getMeasuredHeight() > photoViewer.i0.getMeasuredWidth()) {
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
                    M = ((int) (((cn.M(52.0f) - profileActivity.H5.getTranslationY()) - (((1.0f - profileActivity.I5[1].getAlpha()) * cn.M(72.0f)) * profileActivity.R.c0(9, false))) - (((1.0f - profileActivity.I5[0].getAlpha()) * cn.M(72.0f)) * profileActivity.R.c0(8, true)))) + profileActivity.e7 + profileActivity.d7;
                }
                g69 g69Var = profileActivity.R;
                if (g69Var != null && g69Var.O != null) {
                    f = g69Var.c0(14, false);
                } else {
                    f = 0.0f;
                }
                if (f > 0.0f) {
                    dya dyaVar = profileActivity.R.O;
                    View view = profileActivity.fragmentView;
                    FrameLayout frameLayout = dyaVar.r;
                    if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                        view.getLocationInWindow(new int[2]);
                        frameLayout.getLocationInWindow(new int[2]);
                        i4 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + iArr[1]) - iArr2[1])));
                    }
                    return cn.Y1(Math.min(1.0f, f), M, Math.max(M, i4));
                }
                return M;
            case 20:
                return ((mla) obj).r.getPaddingBottom();
            case 21:
                mcb mcbVar = (mcb) obj;
                return cn.M(10.0f) + ((mcbVar.getHeight() - mcbVar.getPaddingBottom()) - mcbVar.K.getTop());
            case 22:
                return 0;
            case 23:
                FrameLayout frameLayout2 = ((jnb) obj).u1;
                if (frameLayout2 == null) {
                    return 0;
                }
                return frameLayout2.getHeight();
            case 24:
                i3 = ((uub) obj).g1.getEditTextHeight();
                i2 = cn.M(12.0f);
                break;
            default:
                gjc gjcVar = (gjc) obj;
                s79 s79Var = gjcVar.s0;
                if (s79Var == null || s79Var.getVisibility() != 0) {
                    return 0;
                }
                return gjcVar.s0.getMeasuredHeight();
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
                if (((f10) this.b) != null) {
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
    public final void g(u51 u51Var) {
        mo0 c;
        fm8 fm8Var;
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
                y41 y41Var = u51Var.e;
                wx1 wx1Var = (wx1) obj;
                ho0 c2 = wx1Var.P.c(y41Var, null, true);
                boolean z = u51Var.l;
                ux1 ux1Var = wx1Var.Ma;
                if (z) {
                    c = new mo0(ux1Var);
                    c.e = new oo0((byte) 27);
                    c.f(536870911, 536870911);
                    c.e(536870911, 536870911);
                    float O = cn.O(0.66f);
                    float O2 = cn.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.d(536870912, 536870912);
                    c.n = cn.M(6.0f);
                    c.r = cn.M(2.0f);
                } else {
                    c = che.c(ux1Var);
                }
                c2.q(c);
                if (u51Var.l) {
                    f = 24.0f;
                }
                c2.s(cn.M(f));
                y41Var.setCustomBackground(c2);
                return;
            case 8:
            case 9:
                return;
            case 10:
                UndoView[] undoViewArr = ((eq3) obj).C0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    return;
                }
                return;
            case 11:
                return;
            case 12:
                y41 y41Var2 = u51Var.e;
                j75 j75Var = (j75) obj;
                ho0 c3 = j75Var.n1.c(y41Var2, null, true);
                c3.q(che.c(j75Var.K0));
                c3.s(cn.M(16.0f));
                y41Var2.setCustomBackground(c3);
                return;
            case 13:
            case 14:
            case 15:
                return;
            case 16:
                if (u51Var.a == 2 && (fm8Var = ((ql8) obj).y.u1) != null) {
                    nvb nvbVar = ((evb) fm8Var).d;
                    nvbVar.b1 = true;
                    nvbVar.U();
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
        int max;
        int max2;
        int i2;
        int i3;
        int i4;
        PhotoViewer photoViewer;
        byte b = this.a;
        Object obj = this.b;
        int i5 = 0;
        switch (b) {
            case 0:
                return ((l00) obj).w.W.c;
            case 1:
            case 2:
                return 0;
            case 3:
                return cn.m;
            case 4:
                if (((f10) obj) != null) {
                    return 0;
                }
                return cn.m;
            case 5:
            case 6:
                return 0;
            case 7:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + cn.m;
                wx1 wx1Var = (wx1) obj;
                if (((e) wx1Var).actionBar != null) {
                    i5 = ((e) wx1Var).actionBar.getTop() + ((e) wx1Var).actionBar.getMeasuredHeight();
                }
                max = Math.max(currentActionBarHeight, i5);
                max2 = (int) Math.max(0.0f, wx1Var.Y9);
                break;
            case 8:
            case 9:
                return 0;
            case 10:
                eq3 eq3Var = (eq3) obj;
                if (eq3.A0(eq3Var) != null) {
                    i2 = eq3.B0(eq3Var).getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                sp3 sp3Var = eq3Var.D0;
                if (sp3Var != null && sp3Var.getVisibility() == 0) {
                    i3 = eq3Var.D0.getMeasuredHeight();
                } else {
                    i3 = 0;
                }
                int i6 = i2 + i3;
                hq3 hq3Var = eq3Var.O1;
                if (hq3Var != null) {
                    i4 = hq3Var.getHeight();
                } else {
                    i4 = 0;
                }
                int i7 = i6 + i4;
                to3 to3Var = eq3Var.I0;
                if (to3Var != null && eq3Var.K0) {
                    i5 = (int) ((1.0f - to3Var.getCollapsedProgress()) * cn.M(81.0f));
                }
                return cn.M(48.0f) + i7 + i5;
            case 11:
                return 0;
            case 12:
                return cn.m;
            case 13:
            case 14:
            case 15:
                return 0;
            case 16:
                return cn.M(58.0f);
            case 17:
                return a.getCurrentActionBarHeight() + cn.m + ((int) (((ys8) obj).i0.Z1.getAlpha() * photoViewer.Z1.getEditTextHeight()));
            case 18:
                return 0;
            case 19:
                max2 = cn.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 20:
            case 21:
                return 0;
            case 22:
                return (int) (((o65) obj).b + cn.M(58.0f));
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

    private final void F(u51 u51Var) {
    }

    private final void G(u51 u51Var) {
    }

    private final void H(u51 u51Var) {
    }

    private final void I(u51 u51Var) {
    }

    private final void J(u51 u51Var) {
    }

    private final void K(u51 u51Var) {
    }

    private final void L(u51 u51Var) {
    }

    private final void M(u51 u51Var) {
    }

    private final void N(u51 u51Var) {
    }

    private final void O(u51 u51Var) {
    }

    private final void P(u51 u51Var) {
    }

    private final void Q(u51 u51Var) {
    }

    private final void R(u51 u51Var) {
    }

    private final void S(u51 u51Var) {
    }

    private final void T(u51 u51Var) {
    }

    private final void U(u51 u51Var) {
    }

    private final void V(u51 u51Var) {
    }

    private final void W(u51 u51Var) {
    }

    private final void X(u51 u51Var) {
    }

    private final void Y(u51 u51Var) {
    }

    private final void Z(u51 u51Var) {
    }

    private final void a0(u51 u51Var) {
    }

    private final void b0(u51 u51Var) {
    }

    private final void c0(u51 u51Var) {
    }

    private final void d0(u51 u51Var) {
    }

    private final void e0(u51 u51Var) {
    }

    private final void f0(u51 u51Var) {
    }

    private final void g0(u51 u51Var) {
    }

    private final void h0(u51 u51Var) {
    }

    private final void i(float f) {
    }

    private final void i0(u51 u51Var) {
    }

    private final void j(float f) {
    }

    private final void j0(u51 u51Var) {
    }

    private final void k(float f) {
    }

    private final void k0(u51 u51Var) {
    }

    private final void l(float f) {
    }

    private final void l0(u51 u51Var) {
    }

    private final void m(float f) {
    }

    private final void m0(u51 u51Var) {
    }

    private final void n(float f) {
    }

    private final void n0(u51 u51Var) {
    }

    private final void o(float f) {
    }

    private final void o0(u51 u51Var) {
    }

    private final void p(float f) {
    }

    private final void p0(u51 u51Var) {
    }

    private final void q(float f) {
    }

    private final void q0(u51 u51Var) {
    }

    private final void r(float f) {
    }

    private final void r0(u51 u51Var) {
    }

    private final void s(float f) {
    }

    private final void s0(u51 u51Var) {
    }

    private final void t(float f) {
    }

    private final void t0(u51 u51Var) {
    }

    private final void u(float f) {
    }

    private final void u0(u51 u51Var) {
    }

    private final void v(float f) {
    }

    private final void v0(u51 u51Var) {
    }

    private final void w(float f) {
    }

    private final void w0(u51 u51Var) {
    }

    private final void x(float f) {
    }

    private final void x0(u51 u51Var) {
    }

    private final void y(float f) {
    }

    private final void y0(u51 u51Var) {
    }

    private final void z(float f) {
    }

    private final void z0(u51 u51Var) {
    }
}
