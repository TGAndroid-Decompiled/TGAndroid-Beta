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
public final class sy implements p21 {
    public final byte a;
    public final Object b;

    public sy(Object obj, byte b) {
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
                ia1 ia1Var = (ia1) obj;
                ia1Var.R = Math.max(0.0f, (f - ia1Var.S) - ia1Var.Q);
                ia1Var.b0();
                return;
            case 5:
            case 6:
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.k0 = Math.max(0.0f, (f - contactsActivity.l0) - contactsActivity.j0);
                contactsActivity.e0();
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
    public final void c(t31 t31Var) {
        ib8 ib8Var;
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
                if (t31Var.a == 2 && (ib8Var = ((sa8) this.b).y.K1) != null) {
                    gib gibVar = ((xhb) ib8Var).d;
                    gibVar.Y0 = false;
                    gibVar.U();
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
        gi8 gi8Var;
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
                return ((t20) obj).e.t1.getHeight();
            case 2:
                ow0 ow0Var = (ow0) obj;
                if (!(ow0Var.getParent() instanceof q32)) {
                    return 0;
                }
                q32 q32Var = (q32) ow0Var.getParent();
                return (int) ((q32Var.getSwipeOffsetY() + q32Var.getOffsetY()) - q32Var.getTopActionBarOffsetY());
            case 3:
                return 0;
            case 4:
                ia1 ia1Var = (ia1) obj;
                i2 = ia1Var.S;
                i3 = ia1Var.Q;
                break;
            case 5:
                return ((xi1) obj).P.getMeasuredHeight();
            case 6:
                bw1 bw1Var = (bw1) obj;
                oy oyVar = bw1Var.w;
                if (i == 1) {
                    return 0;
                }
                if (i == 1313167187 && bw1Var.d1 != null) {
                    return Math.round(oyVar.d() + ol.M(62.0f));
                }
                return Math.round(bw1Var.U.getInputBubbleHeight() + ol.M(16.0f) + bw1Var.t7(e7c.c) + oyVar.d());
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.l0;
                i3 = contactsActivity.j0;
                break;
            case 8:
                return (int) ((d73) ((eu) obj).c).v;
            case 9:
                rl3 rl3Var = (rl3) obj;
                if (rl3Var.a3 != 0) {
                    return ol.M(60.0f) + rl3Var.m4;
                }
                return rl3Var.F2();
            case 10:
                return 0;
            case 11:
                i3 = ((en6) obj).P;
                i2 = ol.M(64.0f);
                break;
            case 12:
                i3 = cq6.Z((cq6) obj).d;
                i2 = ol.M(72.0f);
                break;
            case 13:
                wq7 wq7Var = (wq7) obj;
                int i5 = wq7Var.H;
                if (wq7Var.G0()) {
                    i4 = 60;
                }
                return ol.M(i4 + 72) + i5;
            case 14:
                if (((sa8) obj).y.r2) {
                    return 0;
                }
                return ol.M(64.0f);
            case 15:
                PhotoViewer photoViewer = ((ci8) obj).y0;
                if (photoViewer.Q4) {
                    qg8 qg8Var = photoViewer.V1;
                    if (qg8Var != null) {
                        i4 = qg8Var.M.l;
                        if (qg8Var.getVisibility() == 0 && ((gi8Var = photoViewer.d) == null || !gi8Var.z())) {
                            i4 = cn9.w(12.0f, photoViewer.V1.getEditTextHeight(), i4);
                        }
                    }
                    gp0 gp0Var = photoViewer.Q0;
                    if (gp0Var != null && gp0Var.getVisibility() == 0) {
                        qg8 qg8Var2 = photoViewer.V1;
                        if (qg8Var2 == null || !qg8Var2.M.c()) {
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
                ph5 ph5Var = photoViewer.m1;
                if (ph5Var != null && ph5Var.c()) {
                    if (ol.P1() || photoViewer.f0.getMeasuredHeight() > photoViewer.f0.getMeasuredWidth()) {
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
                    M = profileActivity.P6 + profileActivity.O6;
                } else {
                    M = ((int) (((ol.M(52.0f) - profileActivity.y5.getTranslationY()) - (((1.0f - profileActivity.z5[1].getAlpha()) * ol.M(72.0f)) * profileActivity.O.b0(9, false))) - (((1.0f - profileActivity.z5[0].getAlpha()) * ol.M(72.0f)) * profileActivity.O.b0(8, true)))) + profileActivity.P6 + profileActivity.O6;
                }
                pw8 pw8Var = profileActivity.O;
                if (pw8Var != null && pw8Var.b0 != null) {
                    f = pw8Var.b0(14, false);
                } else {
                    f = 0.0f;
                }
                if (f > 0.0f) {
                    qla qlaVar = profileActivity.O.b0;
                    View view = profileActivity.fragmentView;
                    FrameLayout frameLayout = qlaVar.r;
                    if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                        view.getLocationInWindow(new int[2]);
                        frameLayout.getLocationInWindow(new int[2]);
                        i4 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + iArr[1]) - iArr2[1])));
                    }
                    return ol.V1(Math.min(1.0f, f), M, Math.max(M, i4));
                }
                return M;
            case 18:
                return ((j9a) obj).r.getPaddingBottom();
            case 19:
                return 0;
            case 20:
                FrameLayout frameLayout2 = ((mab) obj).r1;
                if (frameLayout2 == null) {
                    return 0;
                }
                return frameLayout2.getHeight();
            case 21:
                i3 = ((nhb) obj).d1.getEditTextHeight();
                i2 = ol.M(12.0f);
                break;
            default:
                q5c q5cVar = (q5c) obj;
                rw8 rw8Var = q5cVar.p0;
                if (rw8Var == null || rw8Var.getVisibility() != 0) {
                    return 0;
                }
                return q5cVar.p0.getMeasuredHeight();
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
                if (((nz) this.b) != null) {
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
    public final void g(t31 t31Var) {
        lm0 c;
        ib8 ib8Var;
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
                x21 x21Var = t31Var.e;
                bw1 bw1Var = (bw1) obj;
                gm0 c2 = bw1Var.L.c(x21Var, null, true);
                boolean z = t31Var.l;
                zv1 zv1Var = bw1Var.Da;
                if (z) {
                    c = new lm0(zv1Var);
                    c.e = new on0((byte) 25);
                    c.f(536870911, 536870911);
                    c.e(536870911, 536870911);
                    float O = ol.O(0.66f);
                    float O2 = ol.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.d(536870912, 536870912);
                    c.n = ol.M(6.0f);
                    c.r = ol.M(2.0f);
                } else {
                    c = h0e.c(zv1Var);
                }
                c2.q(c);
                if (t31Var.l) {
                    f = 24.0f;
                }
                c2.s(ol.M(f));
                x21Var.setCustomBackground(c2);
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
                x21 x21Var2 = t31Var.e;
                pz4 pz4Var = (pz4) obj;
                gm0 c3 = pz4Var.k1.c(x21Var2, null, true);
                c3.q(h0e.c(pz4Var.H0));
                c3.s(ol.M(16.0f));
                x21Var2.setCustomBackground(c3);
                return;
            case 11:
            case 12:
            case 13:
                return;
            case 14:
                if (t31Var.a == 2 && (ib8Var = ((sa8) obj).y.K1) != null) {
                    gib gibVar = ((xhb) ib8Var).d;
                    gibVar.Y0 = true;
                    gibVar.U();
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
                return ((ty) obj).w.T.c;
            case 1:
            case 2:
                return 0;
            case 3:
                if (((nz) obj) != null) {
                    return 0;
                }
                return ol.m;
            case 4:
            case 5:
                return 0;
            case 6:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + ol.m;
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
                    i5 = (int) ((1.0f - gk3Var.getCollapsedProgress()) * ol.M(81.0f));
                }
                return ol.M(48.0f) + i7 + i5;
            case 10:
                return ol.m;
            case 11:
            case 12:
            case 13:
                return 0;
            case 14:
                return ol.M(58.0f);
            case 15:
                return a.getCurrentActionBarHeight() + ol.m + ((int) (((ci8) obj).y0.W1.getAlpha() * photoViewer.W1.getEditTextHeight()));
            case 16:
                return 0;
            case 17:
                max2 = ol.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 18:
                return 0;
            case 19:
                return (int) (((x7b) obj).a + ol.M(58.0f));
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

    private final void C(t31 t31Var) {
    }

    private final void D(t31 t31Var) {
    }

    private final void E(t31 t31Var) {
    }

    private final void F(t31 t31Var) {
    }

    private final void G(t31 t31Var) {
    }

    private final void H(t31 t31Var) {
    }

    private final void I(t31 t31Var) {
    }

    private final void J(t31 t31Var) {
    }

    private final void K(t31 t31Var) {
    }

    private final void L(t31 t31Var) {
    }

    private final void M(t31 t31Var) {
    }

    private final void N(t31 t31Var) {
    }

    private final void O(t31 t31Var) {
    }

    private final void P(t31 t31Var) {
    }

    private final void Q(t31 t31Var) {
    }

    private final void R(t31 t31Var) {
    }

    private final void S(t31 t31Var) {
    }

    private final void T(t31 t31Var) {
    }

    private final void U(t31 t31Var) {
    }

    private final void V(t31 t31Var) {
    }

    private final void W(t31 t31Var) {
    }

    private final void X(t31 t31Var) {
    }

    private final void Y(t31 t31Var) {
    }

    private final void Z(t31 t31Var) {
    }

    private final void a0(t31 t31Var) {
    }

    private final void b0(t31 t31Var) {
    }

    private final void c0(t31 t31Var) {
    }

    private final void d0(t31 t31Var) {
    }

    private final void e0(t31 t31Var) {
    }

    private final void f0(t31 t31Var) {
    }

    private final void g0(t31 t31Var) {
    }

    private final void h0(t31 t31Var) {
    }

    private final void i(float f) {
    }

    private final void i0(t31 t31Var) {
    }

    private final void j(float f) {
    }

    private final void j0(t31 t31Var) {
    }

    private final void k(float f) {
    }

    private final void k0(t31 t31Var) {
    }

    private final void l(float f) {
    }

    private final void l0(t31 t31Var) {
    }

    private final void m(float f) {
    }

    private final void m0(t31 t31Var) {
    }

    private final void n(float f) {
    }

    private final void n0(t31 t31Var) {
    }

    private final void o(float f) {
    }

    private final void o0(t31 t31Var) {
    }

    private final void p(float f) {
    }

    private final void p0(t31 t31Var) {
    }

    private final void q(float f) {
    }

    private final void q0(t31 t31Var) {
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
