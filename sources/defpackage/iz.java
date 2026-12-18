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
public final class iz implements s31 {
    public final byte a;
    public final Object b;

    public iz(Object obj, byte b) {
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
            case 22:
            case 23:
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
                nb1 nb1Var = (nb1) obj;
                nb1Var.U = Math.max(0.0f, (f - nb1Var.V) - nb1Var.T);
                nb1Var.i0();
                return;
            case 5:
            case 6:
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.n0 = Math.max(0.0f, (f - contactsActivity.o0) - contactsActivity.m0);
                contactsActivity.k0();
                return;
            case 8:
                return;
            case 9:
                bp3 bp3Var = (bp3) obj;
                UndoView undoView = bp3Var.C0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    bp3Var.z1 = Math.max(0.0f, (f - bp3Var.p4) - bp3Var.s4);
                    bp3Var.D5();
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
            case 22:
            case 23:
            default:
                return;
        }
    }

    @Override
    public final void c(w41 w41Var) {
        tl8 tl8Var;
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
                return;
            case 15:
                if (w41Var.a == 2 && (tl8Var = ((el8) this.b).y.u1) != null) {
                    kub kubVar = ((bub) tl8Var).d;
                    kubVar.b1 = false;
                    kubVar.U();
                    return;
                }
                return;
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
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
                return true;
            case 18:
                if (((ProfileActivity) this.b).B5 == null) {
                    return true;
                }
                return false;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            default:
                return true;
        }
    }

    @Override
    public final int e(int i) {
        int i2;
        int i3;
        ps8 ps8Var;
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
                return ((n30) obj).e.w1.getHeight();
            case 2:
                nx0 nx0Var = (nx0) obj;
                if (!(nx0Var.getParent() instanceof w42)) {
                    return 0;
                }
                w42 w42Var = (w42) nx0Var.getParent();
                return (int) ((w42Var.getSwipeOffsetY() + w42Var.getOffsetY()) - w42Var.getTopActionBarOffsetY());
            case 3:
                return 0;
            case 4:
                nb1 nb1Var = (nb1) obj;
                i2 = nb1Var.V;
                i3 = nb1Var.T;
                break;
            case 5:
                return ((ck1) obj).S.getMeasuredHeight();
            case 6:
                zw1 zw1Var = (zw1) obj;
                ez ezVar = zw1Var.w;
                if (i == 1) {
                    return 0;
                }
                if (i == 1313167187 && zw1Var.g1 != null) {
                    return Math.round(ezVar.d() + cm.M(59.0f));
                }
                return Math.round(zw1Var.X.getInputBubbleHeight() + cm.M(16.0f) + zw1Var.x7(akc.c) + ezVar.d());
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.o0;
                i3 = contactsActivity.m0;
                break;
            case 8:
                return (int) ((c93) ((gfa) obj).c).v;
            case 9:
                bp3 bp3Var = (bp3) obj;
                if (bp3Var.d3 != 0) {
                    return cm.M(60.0f) + bp3Var.p4;
                }
                return bp3Var.M2();
            case 10:
                f71 f71Var = (f71) obj;
                if (f71Var.getVisibility() != 0) {
                    return 0;
                }
                return cm.M(14.0f) + f71Var.getHeight();
            case 11:
                return 0;
            case 12:
                i3 = ((iv6) obj).S;
                i2 = cm.M(64.0f);
                break;
            case 13:
                i3 = uy6.g0((uy6) obj).d;
                i2 = cm.M(72.0f);
                break;
            case 14:
                pz7 pz7Var = (pz7) obj;
                int i5 = pz7Var.K;
                if (pz7Var.S0() != 0) {
                    i4 = 60;
                }
                return cm.M(i4 + 72) + i5;
            case 15:
                if (((el8) obj).y.b2) {
                    return 0;
                }
                return cm.M(64.0f);
            case 16:
                PhotoViewer photoViewer = ((ls8) obj).i0;
                if (photoViewer.T4) {
                    yq8 yq8Var = photoViewer.Y1;
                    if (yq8Var != null) {
                        i4 = yq8Var.P.l;
                        if (yq8Var.getVisibility() == 0 && ((ps8Var = photoViewer.d) == null || !ps8Var.z())) {
                            i4 = le9.w(12.0f, photoViewer.Y1.getEditTextHeight(), i4);
                        }
                    }
                    iq0 iq0Var = photoViewer.T0;
                    if (iq0Var != null && iq0Var.getVisibility() == 0) {
                        yq8 yq8Var2 = photoViewer.Y1;
                        if (yq8Var2 == null || !yq8Var2.P.c()) {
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
                ap5 ap5Var = photoViewer.p1;
                if (ap5Var != null && ap5Var.c()) {
                    if (cm.R1() || photoViewer.i0.getMeasuredHeight() > photoViewer.i0.getMeasuredWidth()) {
                        return (int) ((photoViewer.p1.getAlpha() * photoViewer.p1.getHeight()) + i4);
                    }
                    return i4;
                }
                return i4;
            case 17:
                return ((PremiumPreviewFragment) obj).s0.d;
            case 18:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (profileActivity.B5 == null) {
                    M = profileActivity.l7 + profileActivity.k7;
                } else {
                    M = ((int) (((cm.M(52.0f) - profileActivity.B5.getTranslationY()) - (((1.0f - profileActivity.C5[1].getAlpha()) * cm.M(72.0f)) * profileActivity.R.b0(9, false))) - (((1.0f - profileActivity.C5[0].getAlpha()) * cm.M(72.0f)) * profileActivity.R.b0(8, true)))) + profileActivity.l7 + profileActivity.k7;
                }
                s59 s59Var = profileActivity.R;
                if (s59Var != null && s59Var.O != null) {
                    f = s59Var.b0(14, false);
                } else {
                    f = 0.0f;
                }
                if (f > 0.0f) {
                    mxa mxaVar = profileActivity.R.O;
                    View view = profileActivity.fragmentView;
                    FrameLayout frameLayout = mxaVar.r;
                    if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                        view.getLocationInWindow(new int[2]);
                        frameLayout.getLocationInWindow(new int[2]);
                        i4 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + iArr[1]) - iArr2[1])));
                    }
                    return cm.X1(Math.min(1.0f, f), M, Math.max(M, i4));
                }
                return M;
            case 19:
                return ((uka) obj).r.getPaddingBottom();
            case 20:
                obb obbVar = (obb) obj;
                return cm.M(10.0f) + ((obbVar.getHeight() - obbVar.getPaddingBottom()) - obbVar.K.getTop());
            case 21:
                return 0;
            case 22:
                FrameLayout frameLayout2 = ((lmb) obj).u1;
                if (frameLayout2 == null) {
                    return 0;
                }
                return frameLayout2.getHeight();
            case 23:
                i3 = ((qtb) obj).g1.getEditTextHeight();
                i2 = cm.M(12.0f);
                break;
            default:
                lic licVar = (lic) obj;
                d79 d79Var = licVar.s0;
                if (d79Var == null || d79Var.getVisibility() != 0) {
                    return 0;
                }
                return licVar.s0.getMeasuredHeight();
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
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            default:
                return false;
            case 3:
                if (((f00) this.b) != null) {
                    return true;
                }
                return false;
            case 15:
                if (i == 1 || i == 2 || i == 3) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void g(w41 w41Var) {
        nn0 c;
        tl8 tl8Var;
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
                a41 a41Var = w41Var.e;
                zw1 zw1Var = (zw1) obj;
                hn0 c2 = zw1Var.O.c(a41Var, null, true);
                boolean z = w41Var.l;
                xw1 xw1Var = zw1Var.Ka;
                if (z) {
                    c = new nn0(xw1Var);
                    c.e = new pn0((byte) 27);
                    c.d(536870911, 536870911);
                    c.c(536870911, 536870911);
                    float O = cm.O(0.66f);
                    float O2 = cm.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.b(536870912, 536870912);
                    c.n = cm.M(6.0f);
                    c.r = cm.M(2.0f);
                } else {
                    c = pfe.c(xw1Var);
                }
                c2.q(c);
                if (w41Var.l) {
                    f = 24.0f;
                }
                c2.s(cm.M(f));
                a41Var.setCustomBackground(c2);
                return;
            case 7:
            case 8:
                return;
            case 9:
                UndoView[] undoViewArr = ((bp3) obj).C0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    return;
                }
                return;
            case 10:
                return;
            case 11:
                a41 a41Var2 = w41Var.e;
                e65 e65Var = (e65) obj;
                hn0 c3 = e65Var.n1.c(a41Var2, null, true);
                c3.q(pfe.c(e65Var.K0));
                c3.s(cm.M(16.0f));
                a41Var2.setCustomBackground(c3);
                return;
            case 12:
            case 13:
            case 14:
                return;
            case 15:
                if (w41Var.a == 2 && (tl8Var = ((el8) obj).y.u1) != null) {
                    kub kubVar = ((bub) tl8Var).d;
                    kubVar.b1 = true;
                    kubVar.U();
                    return;
                }
                return;
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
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
                return ((jz) obj).w.W.c;
            case 1:
            case 2:
                return 0;
            case 3:
                if (((f00) obj) != null) {
                    return 0;
                }
                return cm.m;
            case 4:
            case 5:
                return 0;
            case 6:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + cm.m;
                zw1 zw1Var = (zw1) obj;
                aVar = ((e) zw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) zw1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) zw1Var).actionBar;
                    i5 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i5);
                max2 = (int) Math.max(0.0f, zw1Var.W9);
                break;
            case 7:
            case 8:
                return 0;
            case 9:
                bp3 bp3Var = (bp3) obj;
                aVar4 = ((e) bp3Var).actionBar;
                if (aVar4 != null) {
                    aVar5 = ((e) bp3Var).actionBar;
                    i2 = aVar5.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                po3 po3Var = bp3Var.D0;
                if (po3Var != null && po3Var.getVisibility() == 0) {
                    i3 = bp3Var.D0.getMeasuredHeight();
                } else {
                    i3 = 0;
                }
                int i6 = i2 + i3;
                ep3 ep3Var = bp3Var.O1;
                if (ep3Var != null) {
                    i4 = ep3Var.getHeight();
                } else {
                    i4 = 0;
                }
                int i7 = i6 + i4;
                qn3 qn3Var = bp3Var.I0;
                if (qn3Var != null && bp3Var.K0) {
                    i5 = (int) ((1.0f - qn3Var.getCollapsedProgress()) * cm.M(81.0f));
                }
                return cm.M(48.0f) + i7 + i5;
            case 10:
                return 0;
            case 11:
                return cm.m;
            case 12:
            case 13:
            case 14:
                return 0;
            case 15:
                return cm.M(58.0f);
            case 16:
                return a.getCurrentActionBarHeight() + cm.m + ((int) (((ls8) obj).i0.Z1.getAlpha() * photoViewer.Z1.getEditTextHeight()));
            case 17:
                return 0;
            case 18:
                max2 = cm.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 19:
            case 20:
                return 0;
            case 21:
                return (int) (((k55) obj).b + cm.M(58.0f));
            case 22:
            case 23:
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

    private final void E(w41 w41Var) {
    }

    private final void F(w41 w41Var) {
    }

    private final void G(w41 w41Var) {
    }

    private final void H(w41 w41Var) {
    }

    private final void I(w41 w41Var) {
    }

    private final void J(w41 w41Var) {
    }

    private final void K(w41 w41Var) {
    }

    private final void L(w41 w41Var) {
    }

    private final void M(w41 w41Var) {
    }

    private final void N(w41 w41Var) {
    }

    private final void O(w41 w41Var) {
    }

    private final void P(w41 w41Var) {
    }

    private final void Q(w41 w41Var) {
    }

    private final void R(w41 w41Var) {
    }

    private final void S(w41 w41Var) {
    }

    private final void T(w41 w41Var) {
    }

    private final void U(w41 w41Var) {
    }

    private final void V(w41 w41Var) {
    }

    private final void W(w41 w41Var) {
    }

    private final void X(w41 w41Var) {
    }

    private final void Y(w41 w41Var) {
    }

    private final void Z(w41 w41Var) {
    }

    private final void a0(w41 w41Var) {
    }

    private final void b0(w41 w41Var) {
    }

    private final void c0(w41 w41Var) {
    }

    private final void d0(w41 w41Var) {
    }

    private final void e0(w41 w41Var) {
    }

    private final void f0(w41 w41Var) {
    }

    private final void g0(w41 w41Var) {
    }

    private final void h0(w41 w41Var) {
    }

    private final void i(float f) {
    }

    private final void i0(w41 w41Var) {
    }

    private final void j(float f) {
    }

    private final void j0(w41 w41Var) {
    }

    private final void k(float f) {
    }

    private final void k0(w41 w41Var) {
    }

    private final void l(float f) {
    }

    private final void l0(w41 w41Var) {
    }

    private final void m(float f) {
    }

    private final void m0(w41 w41Var) {
    }

    private final void n(float f) {
    }

    private final void n0(w41 w41Var) {
    }

    private final void o(float f) {
    }

    private final void o0(w41 w41Var) {
    }

    private final void p(float f) {
    }

    private final void p0(w41 w41Var) {
    }

    private final void q(float f) {
    }

    private final void q0(w41 w41Var) {
    }

    private final void r(float f) {
    }

    private final void r0(w41 w41Var) {
    }

    private final void s(float f) {
    }

    private final void s0(w41 w41Var) {
    }

    private final void t(float f) {
    }

    private final void t0(w41 w41Var) {
    }

    private final void u(float f) {
    }

    private final void u0(w41 w41Var) {
    }

    private final void v(float f) {
    }

    private final void v0(w41 w41Var) {
    }

    private final void w(float f) {
    }

    private final void w0(w41 w41Var) {
    }

    private final void x(float f) {
    }

    private final void y(float f) {
    }

    private final void z(float f) {
    }
}
