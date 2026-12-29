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
public final class tz implements l31 {
    public final byte a;
    public final Object b;

    public tz(Object obj, byte b) {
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
                ab1 ab1Var = (ab1) obj;
                ab1Var.U = Math.max(0.0f, (f - ab1Var.V) - ab1Var.T);
                ab1Var.j0();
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
                an3 an3Var = (an3) obj;
                UndoView undoView = an3Var.C0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    an3Var.z1 = Math.max(0.0f, (f - an3Var.p4) - an3Var.s4);
                    an3Var.C5();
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
    public final void c(o41 o41Var) {
        pg8 pg8Var;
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
                if (o41Var.a == 2 && (pg8Var = ((ag8) this.b).y.u1) != null) {
                    lmb lmbVar = ((cmb) pg8Var).d;
                    lmbVar.b1 = false;
                    lmbVar.U();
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
        fn8 fn8Var;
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
                return ((x30) obj).e.w1.getHeight();
            case 2:
                hx0 hx0Var = (hx0) obj;
                if (!(hx0Var.getParent() instanceof p32)) {
                    return 0;
                }
                p32 p32Var = (p32) hx0Var.getParent();
                return (int) ((p32Var.getSwipeOffsetY() + p32Var.getOffsetY()) - p32Var.getTopActionBarOffsetY());
            case 3:
                return ((uy0) obj).L.K();
            case 4:
                return 0;
            case 5:
                ab1 ab1Var = (ab1) obj;
                i2 = ab1Var.V;
                i3 = ab1Var.T;
                break;
            case 6:
                return ((kj1) obj).S.getMeasuredHeight();
            case 7:
                yv1 yv1Var = (yv1) obj;
                oz ozVar = yv1Var.w;
                if (i == 1) {
                    return 0;
                }
                if (i == 1313167187 && yv1Var.h1 != null) {
                    return Math.round(ozVar.d() + nm.M(59.0f));
                }
                return Math.round(yv1Var.Y.getInputBubbleHeight() + nm.M(16.0f) + yv1Var.C7(nze.c) + ozVar.d());
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.o0;
                i3 = contactsActivity.m0;
                break;
            case 9:
                return (int) ((c73) ((p8a) obj).c).v;
            case 10:
                an3 an3Var = (an3) obj;
                if (an3Var.d3 != 0) {
                    return nm.M(60.0f) + an3Var.p4;
                }
                return an3Var.M2();
            case 11:
                w61 w61Var = (w61) obj;
                if (w61Var.getVisibility() != 0) {
                    return 0;
                }
                return nm.M(14.0f) + w61Var.getHeight();
            case 12:
                return 0;
            case 13:
                i3 = ((yq6) obj).S;
                i2 = nm.M(64.0f);
                break;
            case 14:
                i3 = gu6.h0((gu6) obj).d;
                i2 = nm.M(72.0f);
                break;
            case 15:
                xu7 xu7Var = (xu7) obj;
                int i5 = xu7Var.K;
                if (xu7Var.P0() != 0) {
                    i4 = 60;
                }
                return nm.M(i4 + 72) + i5;
            case 16:
                if (((ag8) obj).y.b2) {
                    return 0;
                }
                return nm.M(64.0f);
            case 17:
                PhotoViewer photoViewer = ((bn8) obj).i0;
                if (photoViewer.T4) {
                    ql8 ql8Var = photoViewer.Y1;
                    if (ql8Var != null) {
                        i4 = ql8Var.P.l;
                        if (ql8Var.getVisibility() == 0 && ((fn8Var = photoViewer.d) == null || !fn8Var.z())) {
                            i4 = y69.v(12.0f, photoViewer.Y1.getEditTextHeight(), i4);
                        }
                    }
                    fq0 fq0Var = photoViewer.T0;
                    if (fq0Var != null && fq0Var.getVisibility() == 0) {
                        ql8 ql8Var2 = photoViewer.Y1;
                        if (ql8Var2 == null || !ql8Var2.P.c()) {
                            return i4 + photoViewer.T0.getHeight();
                        }
                        return i4;
                    }
                    return i4;
                }
                a6 a6Var = photoViewer.m0;
                if (a6Var != null && a6Var.getVisibility() == 0) {
                    i4 = (int) ((photoViewer.m0.getAlpha() * photoViewer.m0.getHeight()) + 0.0f);
                }
                mk5 mk5Var = photoViewer.p1;
                if (mk5Var != null && mk5Var.c()) {
                    if (nm.S1() || photoViewer.i0.getMeasuredHeight() > photoViewer.i0.getMeasuredWidth()) {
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
                    M = ((int) (((nm.M(52.0f) - profileActivity.H5.getTranslationY()) - (((1.0f - profileActivity.I5[1].getAlpha()) * nm.M(72.0f)) * profileActivity.R.d0(9, false))) - (((1.0f - profileActivity.I5[0].getAlpha()) * nm.M(72.0f)) * profileActivity.R.d0(8, true)))) + profileActivity.e7 + profileActivity.d7;
                }
                e09 e09Var = profileActivity.R;
                if (e09Var != null && e09Var.O != null) {
                    f = e09Var.d0(14, false);
                } else {
                    f = 0.0f;
                }
                if (f > 0.0f) {
                    eqa eqaVar = profileActivity.R.O;
                    View view = profileActivity.fragmentView;
                    FrameLayout frameLayout = eqaVar.r;
                    if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                        view.getLocationInWindow(new int[2]);
                        frameLayout.getLocationInWindow(new int[2]);
                        i4 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + iArr[1]) - iArr2[1])));
                    }
                    return nm.Y1(Math.min(1.0f, f), M, Math.max(M, i4));
                }
                return M;
            case 20:
                return ((wda) obj).r.getPaddingBottom();
            case 21:
                u3b u3bVar = (u3b) obj;
                return nm.M(10.0f) + ((u3bVar.getHeight() - u3bVar.getPaddingBottom()) - u3bVar.K.getTop());
            case 22:
                return 0;
            case 23:
                FrameLayout frameLayout2 = ((meb) obj).u1;
                if (frameLayout2 == null) {
                    return 0;
                }
                return frameLayout2.getHeight();
            case 24:
                i3 = ((rlb) obj).g1.getEditTextHeight();
                i2 = nm.M(12.0f);
                break;
            default:
                xxe xxeVar = (xxe) obj;
                sn8 sn8Var = xxeVar.s0;
                if (sn8Var == null || sn8Var.getVisibility() != 0) {
                    return 0;
                }
                return xxeVar.s0.getMeasuredHeight();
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
                if (((o00) this.b) != null) {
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
    public final void g(o41 o41Var) {
        nn0 c;
        pg8 pg8Var;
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
                t31 t31Var = o41Var.e;
                yv1 yv1Var = (yv1) obj;
                in0 c2 = yv1Var.P.c(t31Var, null, true);
                boolean z = o41Var.l;
                wv1 wv1Var = yv1Var.Na;
                if (z) {
                    c = new nn0(wv1Var);
                    c.e = new pn0((byte) 27);
                    c.f(536870911, 536870911);
                    c.e(536870911, 536870911);
                    float O = nm.O(0.66f);
                    float O2 = nm.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.d(536870912, 536870912);
                    c.n = nm.M(6.0f);
                    c.r = nm.M(2.0f);
                } else {
                    c = awg.c(wv1Var);
                }
                c2.q(c);
                if (o41Var.l) {
                    f = 24.0f;
                }
                c2.s(nm.M(f));
                t31Var.setCustomBackground(c2);
                return;
            case 8:
            case 9:
                return;
            case 10:
                UndoView[] undoViewArr = ((an3) obj).C0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    return;
                }
                return;
            case 11:
                return;
            case 12:
                t31 t31Var2 = o41Var.e;
                g35 g35Var = (g35) obj;
                in0 c3 = g35Var.n1.c(t31Var2, null, true);
                c3.q(awg.c(g35Var.K0));
                c3.s(nm.M(16.0f));
                t31Var2.setCustomBackground(c3);
                return;
            case 13:
            case 14:
            case 15:
                return;
            case 16:
                if (o41Var.a == 2 && (pg8Var = ((ag8) obj).y.u1) != null) {
                    lmb lmbVar = ((cmb) pg8Var).d;
                    lmbVar.b1 = true;
                    lmbVar.U();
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
        a aVar;
        int i2;
        int i3;
        int i4;
        a aVar2;
        PhotoViewer photoViewer;
        byte b = this.a;
        Object obj = this.b;
        int i5 = 0;
        switch (b) {
            case 0:
                return ((uz) obj).w.W.c;
            case 1:
            case 2:
                return 0;
            case 3:
                return nm.m;
            case 4:
                if (((o00) obj) != null) {
                    return 0;
                }
                return nm.m;
            case 5:
            case 6:
                return 0;
            case 7:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + nm.m;
                yv1 yv1Var = (yv1) obj;
                if (((e) yv1Var).actionBar != null) {
                    i5 = ((e) yv1Var).actionBar.getTop() + ((e) yv1Var).actionBar.getMeasuredHeight();
                }
                max = Math.max(currentActionBarHeight, i5);
                max2 = (int) Math.max(0.0f, yv1Var.Z9);
                break;
            case 8:
            case 9:
                return 0;
            case 10:
                an3 an3Var = (an3) obj;
                aVar = ((e) an3Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) an3Var).actionBar;
                    i2 = aVar2.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                om3 om3Var = an3Var.D0;
                if (om3Var != null && om3Var.getVisibility() == 0) {
                    i3 = an3Var.D0.getMeasuredHeight();
                } else {
                    i3 = 0;
                }
                int i6 = i2 + i3;
                dn3 dn3Var = an3Var.O1;
                if (dn3Var != null) {
                    i4 = dn3Var.getHeight();
                } else {
                    i4 = 0;
                }
                int i7 = i6 + i4;
                rl3 rl3Var = an3Var.I0;
                if (rl3Var != null && an3Var.K0) {
                    i5 = (int) ((1.0f - rl3Var.getCollapsedProgress()) * nm.M(81.0f));
                }
                return nm.M(48.0f) + i7 + i5;
            case 11:
                return 0;
            case 12:
                return nm.m;
            case 13:
            case 14:
            case 15:
                return 0;
            case 16:
                return nm.M(58.0f);
            case 17:
                return a.getCurrentActionBarHeight() + nm.m + ((int) (((bn8) obj).i0.Z1.getAlpha() * photoViewer.Z1.getEditTextHeight()));
            case 18:
                return 0;
            case 19:
                max2 = nm.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 20:
            case 21:
                return 0;
            case 22:
                return (int) (((l25) obj).b + nm.M(58.0f));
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

    private final void F(o41 o41Var) {
    }

    private final void G(o41 o41Var) {
    }

    private final void H(o41 o41Var) {
    }

    private final void I(o41 o41Var) {
    }

    private final void J(o41 o41Var) {
    }

    private final void K(o41 o41Var) {
    }

    private final void L(o41 o41Var) {
    }

    private final void M(o41 o41Var) {
    }

    private final void N(o41 o41Var) {
    }

    private final void O(o41 o41Var) {
    }

    private final void P(o41 o41Var) {
    }

    private final void Q(o41 o41Var) {
    }

    private final void R(o41 o41Var) {
    }

    private final void S(o41 o41Var) {
    }

    private final void T(o41 o41Var) {
    }

    private final void U(o41 o41Var) {
    }

    private final void V(o41 o41Var) {
    }

    private final void W(o41 o41Var) {
    }

    private final void X(o41 o41Var) {
    }

    private final void Y(o41 o41Var) {
    }

    private final void Z(o41 o41Var) {
    }

    private final void a0(o41 o41Var) {
    }

    private final void b0(o41 o41Var) {
    }

    private final void c0(o41 o41Var) {
    }

    private final void d0(o41 o41Var) {
    }

    private final void e0(o41 o41Var) {
    }

    private final void f0(o41 o41Var) {
    }

    private final void g0(o41 o41Var) {
    }

    private final void h0(o41 o41Var) {
    }

    private final void i(float f) {
    }

    private final void i0(o41 o41Var) {
    }

    private final void j(float f) {
    }

    private final void j0(o41 o41Var) {
    }

    private final void k(float f) {
    }

    private final void k0(o41 o41Var) {
    }

    private final void l(float f) {
    }

    private final void l0(o41 o41Var) {
    }

    private final void m(float f) {
    }

    private final void m0(o41 o41Var) {
    }

    private final void n(float f) {
    }

    private final void n0(o41 o41Var) {
    }

    private final void o(float f) {
    }

    private final void o0(o41 o41Var) {
    }

    private final void p(float f) {
    }

    private final void p0(o41 o41Var) {
    }

    private final void q(float f) {
    }

    private final void q0(o41 o41Var) {
    }

    private final void r(float f) {
    }

    private final void r0(o41 o41Var) {
    }

    private final void s(float f) {
    }

    private final void s0(o41 o41Var) {
    }

    private final void t(float f) {
    }

    private final void t0(o41 o41Var) {
    }

    private final void u(float f) {
    }

    private final void u0(o41 o41Var) {
    }

    private final void v(float f) {
    }

    private final void v0(o41 o41Var) {
    }

    private final void w(float f) {
    }

    private final void w0(o41 o41Var) {
    }

    private final void x(float f) {
    }

    private final void x0(o41 o41Var) {
    }

    private final void y(float f) {
    }

    private final void y0(o41 o41Var) {
    }

    private final void z(float f) {
    }

    private final void z0(o41 o41Var) {
    }
}
