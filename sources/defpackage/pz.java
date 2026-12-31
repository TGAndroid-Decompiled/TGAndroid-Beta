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
public final class pz implements z21 {
    public final byte a;
    public final Object b;

    public pz(Object obj, byte b) {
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
                la1 la1Var = (la1) obj;
                la1Var.U = Math.max(0.0f, (f - la1Var.V) - la1Var.T);
                la1Var.i0();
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
                jl3 jl3Var = (jl3) obj;
                UndoView undoView = jl3Var.C0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    jl3Var.z1 = Math.max(0.0f, (f - jl3Var.p4) - jl3Var.s4);
                    jl3Var.E5();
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
    public final void c(c41 c41Var) {
        tb8 tb8Var;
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
                if (c41Var.a == 2 && (tb8Var = ((eb8) this.b).y.u1) != null) {
                    efb efbVar = ((web) tb8Var).d;
                    efbVar.b1 = false;
                    efbVar.U();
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
        ki8 ki8Var;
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
                return ((s30) obj).e.w1.getHeight();
            case 2:
                ww0 ww0Var = (ww0) obj;
                if (!(ww0Var.getParent() instanceof l22)) {
                    return 0;
                }
                l22 l22Var = (l22) ww0Var.getParent();
                return (int) ((l22Var.getSwipeOffsetY() + l22Var.getOffsetY()) - l22Var.getTopActionBarOffsetY());
            case 3:
                return ((jy0) obj).L.J();
            case 4:
                return 0;
            case 5:
                la1 la1Var = (la1) obj;
                i2 = la1Var.V;
                i3 = la1Var.T;
                break;
            case 6:
                return ((ti1) obj).S.getMeasuredHeight();
            case 7:
                wu1 wu1Var = (wu1) obj;
                kz kzVar = wu1Var.w;
                if (i == 1) {
                    return 0;
                }
                if (i == 1313167187 && wu1Var.h1 != null) {
                    return Math.round(kzVar.d() + pm.M(59.0f));
                }
                return Math.round(wu1Var.Y.getInputBubbleHeight() + pm.M(16.0f) + wu1Var.C7(v7f.c) + kzVar.d());
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.o0;
                i3 = contactsActivity.m0;
                break;
            case 9:
                return (int) ((n53) ((o2a) obj).c).v;
            case 10:
                jl3 jl3Var = (jl3) obj;
                if (jl3Var.d3 != 0) {
                    return pm.M(60.0f) + jl3Var.p4;
                }
                return jl3Var.M2();
            case 11:
                k61 k61Var = (k61) obj;
                if (k61Var.getVisibility() != 0) {
                    return 0;
                }
                return pm.M(14.0f) + k61Var.getHeight();
            case 12:
                return 0;
            case 13:
                i3 = ((hn6) obj).S;
                i2 = pm.M(64.0f);
                break;
            case 14:
                i3 = jq6.e0((jq6) obj).d;
                i2 = pm.M(72.0f);
                break;
            case 15:
                rq7 rq7Var = (rq7) obj;
                int i5 = rq7Var.K;
                if (rq7Var.P0() != 0) {
                    i4 = 60;
                }
                return pm.M(i4 + 72) + i5;
            case 16:
                if (((eb8) obj).y.b2) {
                    return 0;
                }
                return pm.M(64.0f);
            case 17:
                PhotoViewer photoViewer = ((gi8) obj).i0;
                if (photoViewer.T4) {
                    vg8 vg8Var = photoViewer.Y1;
                    if (vg8Var != null) {
                        i4 = vg8Var.P.l;
                        if (vg8Var.getVisibility() == 0 && ((ki8Var = photoViewer.d) == null || !ki8Var.z())) {
                            i4 = dd8.v(12.0f, photoViewer.Y1.getEditTextHeight(), i4);
                        }
                    }
                    xp0 xp0Var = photoViewer.T0;
                    if (xp0Var != null && xp0Var.getVisibility() == 0) {
                        vg8 vg8Var2 = photoViewer.Y1;
                        if (vg8Var2 == null || !vg8Var2.P.c()) {
                            return i4 + photoViewer.T0.getHeight();
                        }
                        return i4;
                    }
                    return i4;
                }
                c6 c6Var = photoViewer.m0;
                if (c6Var != null && c6Var.getVisibility() == 0) {
                    i4 = (int) ((photoViewer.m0.getAlpha() * photoViewer.m0.getHeight()) + 0.0f);
                }
                kh5 kh5Var = photoViewer.p1;
                if (kh5Var != null && kh5Var.c()) {
                    if (pm.S1() || photoViewer.i0.getMeasuredHeight() > photoViewer.i0.getMeasuredWidth()) {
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
                    M = ((int) (((pm.M(52.0f) - profileActivity.H5.getTranslationY()) - (((1.0f - profileActivity.I5[1].getAlpha()) * pm.M(72.0f)) * profileActivity.R.d0(9, false))) - (((1.0f - profileActivity.I5[0].getAlpha()) * pm.M(72.0f)) * profileActivity.R.d0(8, true)))) + profileActivity.e7 + profileActivity.d7;
                }
                dv8 dv8Var = profileActivity.R;
                if (dv8Var != null && dv8Var.O != null) {
                    f = dv8Var.d0(14, false);
                } else {
                    f = 0.0f;
                }
                if (f > 0.0f) {
                    sja sjaVar = profileActivity.R.O;
                    View view = profileActivity.fragmentView;
                    FrameLayout frameLayout = sjaVar.r;
                    if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                        view.getLocationInWindow(new int[2]);
                        frameLayout.getLocationInWindow(new int[2]);
                        i4 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + iArr[1]) - iArr2[1])));
                    }
                    return pm.Y1(Math.min(1.0f, f), M, Math.max(M, i4));
                }
                return M;
            case 20:
                return ((u7a) obj).r.getPaddingBottom();
            case 21:
                axa axaVar = (axa) obj;
                return pm.M(10.0f) + ((axaVar.getHeight() - axaVar.getPaddingBottom()) - axaVar.K.getTop());
            case 22:
                return 0;
            case 23:
                FrameLayout frameLayout2 = ((l7b) obj).u1;
                if (frameLayout2 == null) {
                    return 0;
                }
                return frameLayout2.getHeight();
            case 24:
                i3 = ((neb) obj).g1.getEditTextHeight();
                i2 = pm.M(12.0f);
                break;
            default:
                l6f l6fVar = (l6f) obj;
                yi8 yi8Var = l6fVar.s0;
                if (yi8Var == null || yi8Var.getVisibility() != 0) {
                    return 0;
                }
                return l6fVar.s0.getMeasuredHeight();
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
                if (((k00) this.b) != null) {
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
    public final void g(c41 c41Var) {
        hn0 c;
        tb8 tb8Var;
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
                h31 h31Var = c41Var.e;
                wu1 wu1Var = (wu1) obj;
                cn0 c2 = wu1Var.P.c(h31Var, null, true);
                boolean z = c41Var.l;
                uu1 uu1Var = wu1Var.Na;
                if (z) {
                    c = new hn0(uu1Var);
                    c.e = new jn0((byte) 27);
                    c.f(536870911, 536870911);
                    c.e(536870911, 536870911);
                    float O = pm.O(0.66f);
                    float O2 = pm.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.d(536870912, 536870912);
                    c.n = pm.M(6.0f);
                    c.r = pm.M(2.0f);
                } else {
                    c = u3h.c(uu1Var);
                }
                c2.q(c);
                if (c41Var.l) {
                    f = 24.0f;
                }
                c2.s(pm.M(f));
                h31Var.setCustomBackground(c2);
                return;
            case 8:
            case 9:
                return;
            case 10:
                UndoView[] undoViewArr = ((jl3) obj).C0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(true, 2);
                    return;
                }
                return;
            case 11:
                return;
            case 12:
                h31 h31Var2 = c41Var.e;
                q05 q05Var = (q05) obj;
                cn0 c3 = q05Var.n1.c(h31Var2, null, true);
                c3.q(u3h.c(q05Var.K0));
                c3.s(pm.M(16.0f));
                h31Var2.setCustomBackground(c3);
                return;
            case 13:
            case 14:
            case 15:
                return;
            case 16:
                if (c41Var.a == 2 && (tb8Var = ((eb8) obj).y.u1) != null) {
                    efb efbVar = ((web) tb8Var).d;
                    efbVar.b1 = true;
                    efbVar.U();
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
                return ((qz) obj).w.W.c;
            case 1:
            case 2:
                return 0;
            case 3:
                return pm.m;
            case 4:
                if (((k00) obj) != null) {
                    return 0;
                }
                return pm.m;
            case 5:
            case 6:
                return 0;
            case 7:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + pm.m;
                wu1 wu1Var = (wu1) obj;
                if (((e) wu1Var).actionBar != null) {
                    i5 = ((e) wu1Var).actionBar.getTop() + ((e) wu1Var).actionBar.getMeasuredHeight();
                }
                max = Math.max(currentActionBarHeight, i5);
                max2 = (int) Math.max(0.0f, wu1Var.Z9);
                break;
            case 8:
            case 9:
                return 0;
            case 10:
                jl3 jl3Var = (jl3) obj;
                if (jl3.z0(jl3Var) != null) {
                    i2 = jl3.A0(jl3Var).getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                yk3 yk3Var = jl3Var.D0;
                if (yk3Var != null && yk3Var.getVisibility() == 0) {
                    i3 = jl3Var.D0.getMeasuredHeight();
                } else {
                    i3 = 0;
                }
                int i6 = i2 + i3;
                ml3 ml3Var = jl3Var.O1;
                if (ml3Var != null) {
                    i4 = ml3Var.getHeight();
                } else {
                    i4 = 0;
                }
                int i7 = i6 + i4;
                bk3 bk3Var = jl3Var.I0;
                if (bk3Var != null && jl3Var.K0) {
                    i5 = (int) ((1.0f - bk3Var.getCollapsedProgress()) * pm.M(81.0f));
                }
                return pm.M(48.0f) + i7 + i5;
            case 11:
                return 0;
            case 12:
                return pm.m;
            case 13:
            case 14:
            case 15:
                return 0;
            case 16:
                return pm.M(58.0f);
            case 17:
                return a.getCurrentActionBarHeight() + pm.m + ((int) (((gi8) obj).i0.Z1.getAlpha() * photoViewer.Z1.getEditTextHeight()));
            case 18:
                return 0;
            case 19:
                max2 = pm.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 20:
            case 21:
                return 0;
            case 22:
                return (int) (((vz4) obj).b + pm.M(58.0f));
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

    private final void F(c41 c41Var) {
    }

    private final void G(c41 c41Var) {
    }

    private final void H(c41 c41Var) {
    }

    private final void I(c41 c41Var) {
    }

    private final void J(c41 c41Var) {
    }

    private final void K(c41 c41Var) {
    }

    private final void L(c41 c41Var) {
    }

    private final void M(c41 c41Var) {
    }

    private final void N(c41 c41Var) {
    }

    private final void O(c41 c41Var) {
    }

    private final void P(c41 c41Var) {
    }

    private final void Q(c41 c41Var) {
    }

    private final void R(c41 c41Var) {
    }

    private final void S(c41 c41Var) {
    }

    private final void T(c41 c41Var) {
    }

    private final void U(c41 c41Var) {
    }

    private final void V(c41 c41Var) {
    }

    private final void W(c41 c41Var) {
    }

    private final void X(c41 c41Var) {
    }

    private final void Y(c41 c41Var) {
    }

    private final void Z(c41 c41Var) {
    }

    private final void a0(c41 c41Var) {
    }

    private final void b0(c41 c41Var) {
    }

    private final void c0(c41 c41Var) {
    }

    private final void d0(c41 c41Var) {
    }

    private final void e0(c41 c41Var) {
    }

    private final void f0(c41 c41Var) {
    }

    private final void g0(c41 c41Var) {
    }

    private final void h0(c41 c41Var) {
    }

    private final void i(float f) {
    }

    private final void i0(c41 c41Var) {
    }

    private final void j(float f) {
    }

    private final void j0(c41 c41Var) {
    }

    private final void k(float f) {
    }

    private final void k0(c41 c41Var) {
    }

    private final void l(float f) {
    }

    private final void l0(c41 c41Var) {
    }

    private final void m(float f) {
    }

    private final void m0(c41 c41Var) {
    }

    private final void n(float f) {
    }

    private final void n0(c41 c41Var) {
    }

    private final void o(float f) {
    }

    private final void o0(c41 c41Var) {
    }

    private final void p(float f) {
    }

    private final void p0(c41 c41Var) {
    }

    private final void q(float f) {
    }

    private final void q0(c41 c41Var) {
    }

    private final void r(float f) {
    }

    private final void r0(c41 c41Var) {
    }

    private final void s(float f) {
    }

    private final void s0(c41 c41Var) {
    }

    private final void t(float f) {
    }

    private final void t0(c41 c41Var) {
    }

    private final void u(float f) {
    }

    private final void u0(c41 c41Var) {
    }

    private final void v(float f) {
    }

    private final void v0(c41 c41Var) {
    }

    private final void w(float f) {
    }

    private final void w0(c41 c41Var) {
    }

    private final void x(float f) {
    }

    private final void x0(c41 c41Var) {
    }

    private final void y(float f) {
    }

    private final void y0(c41 c41Var) {
    }

    private final void z(float f) {
    }

    private final void z0(c41 c41Var) {
    }
}
