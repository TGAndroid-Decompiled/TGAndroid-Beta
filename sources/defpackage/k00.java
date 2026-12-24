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
public final class k00 implements s41 {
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
                mc1 mc1Var = (mc1) obj;
                mc1Var.U = Math.max(0.0f, (f - mc1Var.V) - mc1Var.T);
                mc1Var.i0();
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
                gq3 gq3Var = (gq3) obj;
                UndoView undoView = gq3Var.C0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    gq3Var.z1 = Math.max(0.0f, (f - gq3Var.p4) - gq3Var.s4);
                    gq3Var.C5();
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
    public final void c(w51 w51Var) {
        fn8 fn8Var;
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
                if (w51Var.a == 2 && (fn8Var = ((qm8) this.b).y.u1) != null) {
                    lwb lwbVar = ((cwb) fn8Var).d;
                    lwbVar.b1 = false;
                    lwbVar.U();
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
        cu8 cu8Var;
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
                my0 my0Var = (my0) obj;
                if (!(my0Var.getParent() instanceof t52)) {
                    return 0;
                }
                t52 t52Var = (t52) my0Var.getParent();
                return (int) ((t52Var.getSwipeOffsetY() + t52Var.getOffsetY()) - t52Var.getTopActionBarOffsetY());
            case 3:
                return ((zz0) obj).L.K();
            case 4:
                return 0;
            case 5:
                mc1 mc1Var = (mc1) obj;
                i2 = mc1Var.V;
                i3 = mc1Var.T;
                break;
            case 6:
                return ((al1) obj).S.getMeasuredHeight();
            case 7:
                yx1 yx1Var = (yx1) obj;
                f00 f00Var = yx1Var.w;
                if (i == 1) {
                    return 0;
                }
                if (i == 1313167187 && yx1Var.h1 != null) {
                    return Math.round(f00Var.d() + cn.M(59.0f));
                }
                return Math.round(yx1Var.Y.getInputBubbleHeight() + cn.M(16.0f) + yx1Var.z7(emc.c) + f00Var.d());
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.o0;
                i3 = contactsActivity.m0;
                break;
            case 9:
                return (int) ((ga3) ((wga) obj).c).v;
            case 10:
                gq3 gq3Var = (gq3) obj;
                if (gq3Var.d3 != 0) {
                    return cn.M(60.0f) + gq3Var.p4;
                }
                return gq3Var.M2();
            case 11:
                f81 f81Var = (f81) obj;
                if (f81Var.getVisibility() != 0) {
                    return 0;
                }
                return cn.M(14.0f) + f81Var.getHeight();
            case 12:
                return 0;
            case 13:
                i3 = ((sw6) obj).S;
                i2 = cn.M(64.0f);
                break;
            case 14:
                i3 = f07.g0((f07) obj).d;
                i2 = cn.M(72.0f);
                break;
            case 15:
                c18 c18Var = (c18) obj;
                int i5 = c18Var.K;
                if (c18Var.P0() != 0) {
                    i4 = 60;
                }
                return cn.M(i4 + 72) + i5;
            case 16:
                if (((qm8) obj).y.b2) {
                    return 0;
                }
                return cn.M(64.0f);
            case 17:
                PhotoViewer photoViewer = ((yt8) obj).i0;
                if (photoViewer.T4) {
                    ms8 ms8Var = photoViewer.Y1;
                    if (ms8Var != null) {
                        i4 = ms8Var.P.l;
                        if (ms8Var.getVisibility() == 0 && ((cu8Var = photoViewer.d) == null || !cu8Var.z())) {
                            i4 = dg9.w(12.0f, photoViewer.Y1.getEditTextHeight(), i4);
                        }
                    }
                    ir0 ir0Var = photoViewer.T0;
                    if (ir0Var != null && ir0Var.getVisibility() == 0) {
                        ms8 ms8Var2 = photoViewer.Y1;
                        if (ms8Var2 == null || !ms8Var2.P.c()) {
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
                hq5 hq5Var = photoViewer.p1;
                if (hq5Var != null && hq5Var.c()) {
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
                f79 f79Var = profileActivity.R;
                if (f79Var != null && f79Var.O != null) {
                    f = f79Var.c0(14, false);
                } else {
                    f = 0.0f;
                }
                if (f > 0.0f) {
                    dza dzaVar = profileActivity.R.O;
                    View view = profileActivity.fragmentView;
                    FrameLayout frameLayout = dzaVar.r;
                    if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                        view.getLocationInWindow(new int[2]);
                        frameLayout.getLocationInWindow(new int[2]);
                        i4 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + iArr[1]) - iArr2[1])));
                    }
                    return cn.Y1(Math.min(1.0f, f), M, Math.max(M, i4));
                }
                return M;
            case 20:
                return ((mma) obj).r.getPaddingBottom();
            case 21:
                ldb ldbVar = (ldb) obj;
                return cn.M(10.0f) + ((ldbVar.getHeight() - ldbVar.getPaddingBottom()) - ldbVar.K.getTop());
            case 22:
                return 0;
            case 23:
                FrameLayout frameLayout2 = ((iob) obj).u1;
                if (frameLayout2 == null) {
                    return 0;
                }
                return frameLayout2.getHeight();
            case 24:
                i3 = ((svb) obj).g1.getEditTextHeight();
                i2 = cn.M(12.0f);
                break;
            default:
                qkc qkcVar = (qkc) obj;
                p89 p89Var = qkcVar.s0;
                if (p89Var == null || p89Var.getVisibility() != 0) {
                    return 0;
                }
                return qkcVar.s0.getMeasuredHeight();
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
    public final void g(w51 w51Var) {
        no0 c;
        fn8 fn8Var;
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
                a51 a51Var = w51Var.e;
                yx1 yx1Var = (yx1) obj;
                io0 c2 = yx1Var.P.c(a51Var, null, true);
                boolean z = w51Var.l;
                wx1 wx1Var = yx1Var.Ma;
                if (z) {
                    c = new no0(wx1Var);
                    c.e = new po0((byte) 27);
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
                    c = fie.c(wx1Var);
                }
                c2.q(c);
                if (w51Var.l) {
                    f = 24.0f;
                }
                c2.s(cn.M(f));
                a51Var.setCustomBackground(c2);
                return;
            case 8:
            case 9:
                return;
            case 10:
                UndoView[] undoViewArr = ((gq3) obj).C0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    return;
                }
                return;
            case 11:
                return;
            case 12:
                a51 a51Var2 = w51Var.e;
                m75 m75Var = (m75) obj;
                io0 c3 = m75Var.n1.c(a51Var2, null, true);
                c3.q(fie.c(m75Var.K0));
                c3.s(cn.M(16.0f));
                a51Var2.setCustomBackground(c3);
                return;
            case 13:
            case 14:
            case 15:
                return;
            case 16:
                if (w51Var.a == 2 && (fn8Var = ((qm8) obj).y.u1) != null) {
                    lwb lwbVar = ((cwb) fn8Var).d;
                    lwbVar.b1 = true;
                    lwbVar.U();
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
                yx1 yx1Var = (yx1) obj;
                aVar = ((e) yx1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) yx1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) yx1Var).actionBar;
                    i5 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i5);
                max2 = (int) Math.max(0.0f, yx1Var.Y9);
                break;
            case 8:
            case 9:
                return 0;
            case 10:
                gq3 gq3Var = (gq3) obj;
                if (gq3.A0(gq3Var) != null) {
                    i2 = gq3.B0(gq3Var).getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                up3 up3Var = gq3Var.D0;
                if (up3Var != null && up3Var.getVisibility() == 0) {
                    i3 = gq3Var.D0.getMeasuredHeight();
                } else {
                    i3 = 0;
                }
                int i6 = i2 + i3;
                jq3 jq3Var = gq3Var.O1;
                if (jq3Var != null) {
                    i4 = jq3Var.getHeight();
                } else {
                    i4 = 0;
                }
                int i7 = i6 + i4;
                vo3 vo3Var = gq3Var.I0;
                if (vo3Var != null && gq3Var.K0) {
                    i5 = (int) ((1.0f - vo3Var.getCollapsedProgress()) * cn.M(81.0f));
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
                return a.getCurrentActionBarHeight() + cn.m + ((int) (((yt8) obj).i0.Z1.getAlpha() * photoViewer.Z1.getEditTextHeight()));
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
                return (int) (((r65) obj).b + cn.M(58.0f));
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

    private final void F(w51 w51Var) {
    }

    private final void G(w51 w51Var) {
    }

    private final void H(w51 w51Var) {
    }

    private final void I(w51 w51Var) {
    }

    private final void J(w51 w51Var) {
    }

    private final void K(w51 w51Var) {
    }

    private final void L(w51 w51Var) {
    }

    private final void M(w51 w51Var) {
    }

    private final void N(w51 w51Var) {
    }

    private final void O(w51 w51Var) {
    }

    private final void P(w51 w51Var) {
    }

    private final void Q(w51 w51Var) {
    }

    private final void R(w51 w51Var) {
    }

    private final void S(w51 w51Var) {
    }

    private final void T(w51 w51Var) {
    }

    private final void U(w51 w51Var) {
    }

    private final void V(w51 w51Var) {
    }

    private final void W(w51 w51Var) {
    }

    private final void X(w51 w51Var) {
    }

    private final void Y(w51 w51Var) {
    }

    private final void Z(w51 w51Var) {
    }

    private final void a0(w51 w51Var) {
    }

    private final void b0(w51 w51Var) {
    }

    private final void c0(w51 w51Var) {
    }

    private final void d0(w51 w51Var) {
    }

    private final void e0(w51 w51Var) {
    }

    private final void f0(w51 w51Var) {
    }

    private final void g0(w51 w51Var) {
    }

    private final void h0(w51 w51Var) {
    }

    private final void i(float f) {
    }

    private final void i0(w51 w51Var) {
    }

    private final void j(float f) {
    }

    private final void j0(w51 w51Var) {
    }

    private final void k(float f) {
    }

    private final void k0(w51 w51Var) {
    }

    private final void l(float f) {
    }

    private final void l0(w51 w51Var) {
    }

    private final void m(float f) {
    }

    private final void m0(w51 w51Var) {
    }

    private final void n(float f) {
    }

    private final void n0(w51 w51Var) {
    }

    private final void o(float f) {
    }

    private final void o0(w51 w51Var) {
    }

    private final void p(float f) {
    }

    private final void p0(w51 w51Var) {
    }

    private final void q(float f) {
    }

    private final void q0(w51 w51Var) {
    }

    private final void r(float f) {
    }

    private final void r0(w51 w51Var) {
    }

    private final void s(float f) {
    }

    private final void s0(w51 w51Var) {
    }

    private final void t(float f) {
    }

    private final void t0(w51 w51Var) {
    }

    private final void u(float f) {
    }

    private final void u0(w51 w51Var) {
    }

    private final void v(float f) {
    }

    private final void v0(w51 w51Var) {
    }

    private final void w(float f) {
    }

    private final void w0(w51 w51Var) {
    }

    private final void x(float f) {
    }

    private final void x0(w51 w51Var) {
    }

    private final void y(float f) {
    }

    private final void y0(w51 w51Var) {
    }

    private final void z(float f) {
    }

    private final void z0(w51 w51Var) {
    }
}
