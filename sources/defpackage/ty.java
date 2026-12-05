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
public final class ty implements q21 {
    public final byte a;
    public final Object b;

    public ty(Object obj, byte b) {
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
            case 19:
            case 20:
            case 21:
            default:
                return true;
            case 6:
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
                return;
            case 4:
                ja1 ja1Var = (ja1) obj;
                ja1Var.R = Math.max(0.0f, (f - ja1Var.S) - ja1Var.Q);
                ja1Var.b0();
                return;
            case 5:
            case 6:
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.k0 = Math.max(0.0f, (f - contactsActivity.l0) - contactsActivity.j0);
                contactsActivity.d0();
                return;
            case 8:
                return;
            case 9:
                rl3 rl3Var = (rl3) obj;
                UndoView undoView = rl3Var.z0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    rl3Var.w1 = Math.max(0.0f, (f - rl3Var.m4) - rl3Var.p4);
                    rl3Var.u5();
                    return;
                }
                return;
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
            default:
                return;
        }
    }

    @Override
    public final void c(u31 u31Var) {
        sc8 sc8Var;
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
                return;
            case 14:
                if (u31Var.a == 2 && (sc8Var = ((dc8) this.b).y.K1) != null) {
                    ujb ujbVar = ((ljb) sc8Var).d;
                    ujbVar.Y0 = false;
                    ujbVar.U();
                    return;
                }
                return;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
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
                return true;
            case 17:
                if (((ProfileActivity) this.b).y5 == null) {
                    return true;
                }
                return false;
            case 18:
            case 19:
            case 20:
            case 21:
            default:
                return true;
        }
    }

    @Override
    public final int e(int i) {
        int i2;
        int i3;
        oj8 oj8Var;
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
                return ((u20) obj).e.t1.getHeight();
            case 2:
                pw0 pw0Var = (pw0) obj;
                if (!(pw0Var.getParent() instanceof q32)) {
                    return 0;
                }
                q32 q32Var = (q32) pw0Var.getParent();
                return (int) ((q32Var.getSwipeOffsetY() + q32Var.getOffsetY()) - q32Var.getTopActionBarOffsetY());
            case 3:
                return 0;
            case 4:
                ja1 ja1Var = (ja1) obj;
                i2 = ja1Var.S;
                i3 = ja1Var.Q;
                break;
            case 5:
                return ((xi1) obj).P.getMeasuredHeight();
            case 6:
                bw1 bw1Var = (bw1) obj;
                py pyVar = bw1Var.w;
                if (i == 1) {
                    return 0;
                }
                if (i == 1313167187 && bw1Var.d1 != null) {
                    return Math.round(pyVar.d() + pl.M(59.0f));
                }
                return Math.round(bw1Var.U.getInputBubbleHeight() + pl.M(16.0f) + bw1Var.t7(t8c.c) + pyVar.d());
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.l0;
                i3 = contactsActivity.j0;
                break;
            case 8:
                return (int) ((d73) ((fu) obj).c).v;
            case 9:
                rl3 rl3Var = (rl3) obj;
                if (rl3Var.a3 != 0) {
                    return pl.M(60.0f) + rl3Var.m4;
                }
                return rl3Var.F2();
            case 10:
                return 0;
            case 11:
                i3 = ((qn6) obj).P;
                i2 = pl.M(64.0f);
                break;
            case 12:
                i3 = pq6.Z((pq6) obj).d;
                i2 = pl.M(72.0f);
                break;
            case 13:
                lr7 lr7Var = (lr7) obj;
                int i5 = lr7Var.H;
                if (lr7Var.H0() != 0) {
                    i4 = 60;
                }
                return pl.M(i4 + 72) + i5;
            case 14:
                if (((dc8) obj).y.r2) {
                    return 0;
                }
                return pl.M(64.0f);
            case 15:
                PhotoViewer photoViewer = ((kj8) obj).y0;
                if (photoViewer.Q4) {
                    yh8 yh8Var = photoViewer.V1;
                    if (yh8Var != null) {
                        i4 = yh8Var.M.l;
                        if (yh8Var.getVisibility() == 0 && ((oj8Var = photoViewer.d) == null || !oj8Var.z())) {
                            i4 = io9.v(12.0f, photoViewer.V1.getEditTextHeight(), i4);
                        }
                    }
                    hp0 hp0Var = photoViewer.Q0;
                    if (hp0Var != null && hp0Var.getVisibility() == 0) {
                        yh8 yh8Var2 = photoViewer.V1;
                        if (yh8Var2 == null || !yh8Var2.M.c()) {
                            return i4 + photoViewer.Q0.getHeight();
                        }
                        return i4;
                    }
                    return i4;
                }
                b6 b6Var = photoViewer.j0;
                if (b6Var != null && b6Var.getVisibility() == 0) {
                    i4 = (int) ((photoViewer.j0.getAlpha() * photoViewer.j0.getHeight()) + 0.0f);
                }
                zh5 zh5Var = photoViewer.m1;
                if (zh5Var != null && zh5Var.c()) {
                    if (pl.Q1() || photoViewer.f0.getMeasuredHeight() > photoViewer.f0.getMeasuredWidth()) {
                        return (int) ((photoViewer.m1.getAlpha() * photoViewer.m1.getHeight()) + i4);
                    }
                    return i4;
                }
                return i4;
            case 16:
                return ((PremiumPreviewFragment) obj).p0.d;
            case 17:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (profileActivity.y5 == null) {
                    M = profileActivity.Q6 + profileActivity.P6;
                } else {
                    M = ((int) (((pl.M(52.0f) - profileActivity.y5.getTranslationY()) - (((1.0f - profileActivity.z5[1].getAlpha()) * pl.M(72.0f)) * profileActivity.O.d0(9, false))) - (((1.0f - profileActivity.z5[0].getAlpha()) * pl.M(72.0f)) * profileActivity.O.d0(8, true)))) + profileActivity.Q6 + profileActivity.P6;
                }
                wx8 wx8Var = profileActivity.O;
                if (wx8Var != null && wx8Var.b0 != null) {
                    f = wx8Var.d0(14, false);
                } else {
                    f = 0.0f;
                }
                if (f > 0.0f) {
                    ana anaVar = profileActivity.O.b0;
                    View view = profileActivity.fragmentView;
                    FrameLayout frameLayout = anaVar.r;
                    if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                        view.getLocationInWindow(new int[2]);
                        frameLayout.getLocationInWindow(new int[2]);
                        i4 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + iArr[1]) - iArr2[1])));
                    }
                    return pl.W1(Math.min(1.0f, f), M, Math.max(M, i4));
                }
                return M;
            case 18:
                return ((raa) obj).r.getPaddingBottom();
            case 19:
                return 0;
            case 20:
                FrameLayout frameLayout2 = ((zbb) obj).r1;
                if (frameLayout2 == null) {
                    return 0;
                }
                return frameLayout2.getHeight();
            case 21:
                i3 = ((bjb) obj).d1.getEditTextHeight();
                i2 = pl.M(12.0f);
                break;
            default:
                f7c f7cVar = (f7c) obj;
                yx8 yx8Var = f7cVar.p0;
                if (yx8Var == null || yx8Var.getVisibility() != 0) {
                    return 0;
                }
                return f7cVar.p0.getMeasuredHeight();
        }
        return i2 + i3;
    }

    @Override
    public final boolean f(int i) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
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
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            default:
                return false;
            case 3:
                if (((oz) this.b) != null) {
                    return true;
                }
                return false;
            case 14:
                if (i == 1 || i == 2 || i == 3) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void g(u31 u31Var) {
        mm0 c;
        sc8 sc8Var;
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
                return;
            case 6:
                y21 y21Var = u31Var.e;
                bw1 bw1Var = (bw1) obj;
                hm0 c2 = bw1Var.L.c(y21Var, null, true);
                boolean z = u31Var.l;
                zv1 zv1Var = bw1Var.Da;
                if (z) {
                    c = new mm0(zv1Var);
                    c.e = new pn0((byte) 25);
                    c.f(536870911, 536870911);
                    c.e(536870911, 536870911);
                    float O = pl.O(0.66f);
                    float O2 = pl.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.d(536870912, 536870912);
                    c.n = pl.M(6.0f);
                    c.r = pl.M(2.0f);
                } else {
                    c = x1e.c(zv1Var);
                }
                c2.q(c);
                if (u31Var.l) {
                    f = 24.0f;
                }
                c2.s(pl.M(f));
                y21Var.setCustomBackground(c2);
                return;
            case 7:
            case 8:
                return;
            case 9:
                UndoView[] undoViewArr = ((rl3) obj).z0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    return;
                }
                return;
            case 10:
                y21 y21Var2 = u31Var.e;
                zz4 zz4Var = (zz4) obj;
                hm0 c3 = zz4Var.k1.c(y21Var2, null, true);
                c3.q(x1e.c(zz4Var.H0));
                c3.s(pl.M(16.0f));
                y21Var2.setCustomBackground(c3);
                return;
            case 11:
            case 12:
            case 13:
                return;
            case 14:
                if (u31Var.a == 2 && (sc8Var = ((dc8) obj).y.K1) != null) {
                    ujb ujbVar = ((ljb) sc8Var).d;
                    ujbVar.Y0 = true;
                    ujbVar.U();
                    return;
                }
                return;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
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
        a aVar4;
        int i2;
        int i3;
        int i4;
        a aVar5;
        PhotoViewer photoViewer;
        byte b = this.a;
        Object obj = this.b;
        int i5 = 0;
        switch (b) {
            case 0:
                return ((uy) obj).w.T.c;
            case 1:
            case 2:
                return 0;
            case 3:
                if (((oz) obj) != null) {
                    return 0;
                }
                return pl.m;
            case 4:
            case 5:
                return 0;
            case 6:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + pl.m;
                bw1 bw1Var = (bw1) obj;
                aVar = ((e) bw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) bw1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) bw1Var).actionBar;
                    i5 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i5);
                max2 = (int) Math.max(0.0f, bw1Var.S9);
                break;
            case 7:
            case 8:
                return 0;
            case 9:
                rl3 rl3Var = (rl3) obj;
                aVar4 = ((e) rl3Var).actionBar;
                if (aVar4 != null) {
                    aVar5 = ((e) rl3Var).actionBar;
                    i2 = aVar5.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                fl3 fl3Var = rl3Var.A0;
                if (fl3Var != null && fl3Var.getVisibility() == 0) {
                    i3 = rl3Var.A0.getMeasuredHeight();
                } else {
                    i3 = 0;
                }
                int i6 = i2 + i3;
                ul3 ul3Var = rl3Var.L1;
                if (ul3Var != null) {
                    i4 = ul3Var.getHeight();
                } else {
                    i4 = 0;
                }
                int i7 = i6 + i4;
                gk3 gk3Var = rl3Var.F0;
                if (gk3Var != null && rl3Var.H0) {
                    i5 = (int) ((1.0f - gk3Var.getCollapsedProgress()) * pl.M(81.0f));
                }
                return pl.M(48.0f) + i7 + i5;
            case 10:
                return pl.m;
            case 11:
            case 12:
            case 13:
                return 0;
            case 14:
                return pl.M(58.0f);
            case 15:
                return a.getCurrentActionBarHeight() + pl.m + ((int) (((kj8) obj).y0.W1.getAlpha() * photoViewer.W1.getEditTextHeight()));
            case 16:
                return 0;
            case 17:
                max2 = pl.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 18:
                return 0;
            case 19:
                return (int) (((l9b) obj).a + pl.M(58.0f));
            case 20:
            case 21:
            default:
                return 0;
        }
        return max + max2;
    }

    private final void A(float f) {
    }

    private final void B(float f) {
    }

    private final void C(u31 u31Var) {
    }

    private final void D(u31 u31Var) {
    }

    private final void E(u31 u31Var) {
    }

    private final void F(u31 u31Var) {
    }

    private final void G(u31 u31Var) {
    }

    private final void H(u31 u31Var) {
    }

    private final void I(u31 u31Var) {
    }

    private final void J(u31 u31Var) {
    }

    private final void K(u31 u31Var) {
    }

    private final void L(u31 u31Var) {
    }

    private final void M(u31 u31Var) {
    }

    private final void N(u31 u31Var) {
    }

    private final void O(u31 u31Var) {
    }

    private final void P(u31 u31Var) {
    }

    private final void Q(u31 u31Var) {
    }

    private final void R(u31 u31Var) {
    }

    private final void S(u31 u31Var) {
    }

    private final void T(u31 u31Var) {
    }

    private final void U(u31 u31Var) {
    }

    private final void V(u31 u31Var) {
    }

    private final void W(u31 u31Var) {
    }

    private final void X(u31 u31Var) {
    }

    private final void Y(u31 u31Var) {
    }

    private final void Z(u31 u31Var) {
    }

    private final void a0(u31 u31Var) {
    }

    private final void b0(u31 u31Var) {
    }

    private final void c0(u31 u31Var) {
    }

    private final void d0(u31 u31Var) {
    }

    private final void e0(u31 u31Var) {
    }

    private final void f0(u31 u31Var) {
    }

    private final void g0(u31 u31Var) {
    }

    private final void h0(u31 u31Var) {
    }

    private final void i(float f) {
    }

    private final void i0(u31 u31Var) {
    }

    private final void j(float f) {
    }

    private final void j0(u31 u31Var) {
    }

    private final void k(float f) {
    }

    private final void k0(u31 u31Var) {
    }

    private final void l(float f) {
    }

    private final void l0(u31 u31Var) {
    }

    private final void m(float f) {
    }

    private final void m0(u31 u31Var) {
    }

    private final void n(float f) {
    }

    private final void n0(u31 u31Var) {
    }

    private final void o(float f) {
    }

    private final void o0(u31 u31Var) {
    }

    private final void p(float f) {
    }

    private final void p0(u31 u31Var) {
    }

    private final void q(float f) {
    }

    private final void q0(u31 u31Var) {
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
