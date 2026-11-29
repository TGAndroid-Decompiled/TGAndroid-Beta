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
public final class s20 implements r21 {
    public final byte a;
    public final Object b;

    public s20(Object obj, byte b) {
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
            case 19:
            case 20:
            case 21:
            default:
                return true;
            case 5:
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
                return;
            case 3:
                ka1 ka1Var = (ka1) obj;
                ka1Var.R = Math.max(0.0f, (f - ka1Var.S) - ka1Var.Q);
                ka1Var.b0();
                return;
            case 4:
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
                bl3 bl3Var = (bl3) obj;
                UndoView undoView = bl3Var.z0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    bl3Var.w1 = Math.max(0.0f, (f - bl3Var.m4) - bl3Var.p4);
                    bl3Var.u5();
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
    public final void c(v31 v31Var) {
        s88 s88Var;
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
                if (v31Var.a == 2 && (s88Var = ((c88) this.b).y.G1) != null) {
                    lfb lfbVar = ((cfb) s88Var).d;
                    lfbVar.Y0 = false;
                    lfbVar.U();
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
                if (((ProfileActivity) this.b).D5 == null) {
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
        of8 of8Var;
        int L;
        float f;
        int[] iArr;
        int[] iArr2;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((w20) obj).e.x1.getHeight();
            case 1:
                qw0 qw0Var = (qw0) obj;
                if (!(qw0Var.getParent() instanceof j32)) {
                    return 0;
                }
                j32 j32Var = (j32) qw0Var.getParent();
                return (int) ((j32Var.getSwipeOffsetY() + j32Var.getOffsetY()) - j32Var.getTopActionBarOffsetY());
            case 2:
                return 0;
            case 3:
                ka1 ka1Var = (ka1) obj;
                i2 = ka1Var.S;
                i3 = ka1Var.Q;
                break;
            case 4:
                return ((wi1) obj).P.getMeasuredHeight();
            case 5:
                zv1 zv1Var = (zv1) obj;
                rr1 rr1Var = zv1Var.w;
                if (i == 1) {
                    return 0;
                }
                if (i == 1313167187 && zv1Var.d1 != null) {
                    return Math.round(rr1Var.d() + hm.L(62.0f));
                }
                return Math.round(zv1Var.U.getInputBubbleHeight() + hm.L(16.0f) + zv1Var.u7(i4c.c) + rr1Var.d());
            case 6:
                return ((t62) obj).c.b.O() + hm.L(126.0f);
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.l0;
                i3 = contactsActivity.j0;
                break;
            case 8:
                return (int) ((l63) ((su) obj).c).v;
            case 9:
                bl3 bl3Var = (bl3) obj;
                if (bl3Var.a3 != 0) {
                    return hm.L(60.0f) + bl3Var.m4;
                }
                return bl3Var.F2();
            case 10:
                return 0;
            case 11:
                i3 = ((fl6) obj).O;
                i2 = hm.L(64.0f);
                break;
            case 12:
                i3 = co6.Z((co6) obj).d;
                i2 = hm.L(72.0f);
                break;
            case 13:
                qo7 qo7Var = (qo7) obj;
                int i5 = qo7Var.G;
                if (qo7Var.s0()) {
                    i4 = 60;
                }
                return hm.L(i4 + 72) + i5;
            case 14:
                if (((c88) obj).y.n2) {
                    return 0;
                }
                return hm.L(64.0f);
            case 15:
                PhotoViewer photoViewer = ((kf8) obj).u0;
                if (photoViewer.Q4) {
                    yd8 yd8Var = photoViewer.V1;
                    if (yd8Var != null) {
                        i4 = yd8Var.M.l;
                        if (yd8Var.getVisibility() == 0 && ((of8Var = photoViewer.d) == null || !of8Var.z())) {
                            i4 = mk9.w(12.0f, photoViewer.V1.getEditTextHeight(), i4);
                        }
                    }
                    jp0 jp0Var = photoViewer.Q0;
                    if (jp0Var != null && jp0Var.getVisibility() == 0) {
                        yd8 yd8Var2 = photoViewer.V1;
                        if (yd8Var2 == null || !yd8Var2.M.c()) {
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
                pf5 pf5Var = photoViewer.m1;
                if (pf5Var != null && pf5Var.c()) {
                    if (hm.O1() || photoViewer.f0.getMeasuredHeight() > photoViewer.f0.getMeasuredWidth()) {
                        return (int) ((photoViewer.m1.getAlpha() * photoViewer.m1.getHeight()) + i4);
                    }
                    return i4;
                }
                return i4;
            case 16:
                return ((PremiumPreviewFragment) obj).p0.d;
            case 17:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (profileActivity.D5 == null) {
                    L = profileActivity.U6 + profileActivity.T6;
                } else {
                    L = ((int) (((hm.L(52.0f) - profileActivity.D5.getTranslationY()) - (((1.0f - profileActivity.E5[1].getAlpha()) * hm.L(72.0f)) * profileActivity.O.b0(9, false))) - (((1.0f - profileActivity.E5[0].getAlpha()) * hm.L(72.0f)) * profileActivity.O.b0(8, true)))) + profileActivity.U6 + profileActivity.T6;
                }
                vt8 vt8Var = profileActivity.O;
                if (vt8Var != null && vt8Var.b0 != null) {
                    f = vt8Var.b0(14, false);
                } else {
                    f = 0.0f;
                }
                if (f > 0.0f) {
                    xia xiaVar = profileActivity.O.b0;
                    View view = profileActivity.fragmentView;
                    FrameLayout frameLayout = xiaVar.r;
                    if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                        view.getLocationInWindow(new int[2]);
                        frameLayout.getLocationInWindow(new int[2]);
                        i4 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + iArr[1]) - iArr2[1])));
                    }
                    return hm.U1(Math.min(1.0f, f), L, Math.max(L, i4));
                }
                return L;
            case 18:
                return ((r6a) obj).r.getPaddingBottom();
            case 19:
                return 0;
            case 20:
                FrameLayout frameLayout2 = ((p7b) obj).v1;
                if (frameLayout2 == null) {
                    return 0;
                }
                return frameLayout2.getHeight();
            case 21:
                i3 = ((seb) obj).d1.getEditTextHeight();
                i2 = hm.L(12.0f);
                break;
            default:
                u2c u2cVar = (u2c) obj;
                xt8 xt8Var = u2cVar.p0;
                if (xt8Var == null || xt8Var.getVisibility() != 0) {
                    return 0;
                }
                return u2cVar.p0.getMeasuredHeight();
        }
        return i2 + i3;
    }

    @Override
    public final boolean f(int i) {
        switch (this.a) {
            case 0:
            case 1:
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
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            default:
                return false;
            case 2:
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
    public final void g(v31 v31Var) {
        om0 c;
        s88 s88Var;
        byte b = this.a;
        float f = 16.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                return;
            case 5:
                z21 z21Var = v31Var.e;
                zv1 zv1Var = (zv1) obj;
                jm0 c2 = zv1Var.L.c(z21Var, null, true);
                boolean z = v31Var.l;
                xv1 xv1Var = zv1Var.Ca;
                if (z) {
                    c = new om0(xv1Var);
                    c.e = new rn0((byte) 25);
                    c.f(536870911, 536870911);
                    c.e(536870911, 536870911);
                    float N = hm.N(0.66f);
                    float N2 = hm.N(0.66f);
                    c.f = N;
                    c.h = N2;
                    c.d(536870912, 536870912);
                    c.n = hm.L(6.0f);
                    c.r = hm.L(2.0f);
                } else {
                    c = swd.c(xv1Var);
                }
                c2.q(c);
                if (v31Var.l) {
                    f = 24.0f;
                }
                c2.s(hm.L(f));
                z21Var.setCustomBackground(c2);
                return;
            case 6:
            case 7:
            case 8:
                return;
            case 9:
                UndoView[] undoViewArr = ((bl3) obj).z0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    return;
                }
                return;
            case 10:
                z21 z21Var2 = v31Var.e;
                ay4 ay4Var = (ay4) obj;
                jm0 c3 = ay4Var.o1.c(z21Var2, null, true);
                c3.q(swd.c(ay4Var.J0));
                c3.s(hm.L(16.0f));
                z21Var2.setCustomBackground(c3);
                return;
            case 11:
            case 12:
            case 13:
                return;
            case 14:
                if (v31Var.a == 2 && (s88Var = ((c88) obj).y.G1) != null) {
                    lfb lfbVar = ((cfb) s88Var).d;
                    lfbVar.Y0 = true;
                    lfbVar.U();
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
            case 1:
                return 0;
            case 2:
                if (((oz) obj) != null) {
                    return 0;
                }
                return hm.m;
            case 3:
            case 4:
                return 0;
            case 5:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + hm.m;
                zv1 zv1Var = (zv1) obj;
                aVar = ((e) zv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) zv1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) zv1Var).actionBar;
                    i5 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i5);
                max2 = (int) Math.max(0.0f, zv1Var.R9);
                break;
            case 6:
            case 7:
            case 8:
                return 0;
            case 9:
                bl3 bl3Var = (bl3) obj;
                aVar4 = ((e) bl3Var).actionBar;
                if (aVar4 != null) {
                    aVar5 = ((e) bl3Var).actionBar;
                    i2 = aVar5.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                ok3 ok3Var = bl3Var.A0;
                if (ok3Var != null && ok3Var.getVisibility() == 0) {
                    i3 = bl3Var.A0.getMeasuredHeight();
                } else {
                    i3 = 0;
                }
                int i6 = i2 + i3;
                el3 el3Var = bl3Var.L1;
                if (el3Var != null) {
                    i4 = el3Var.getHeight();
                } else {
                    i4 = 0;
                }
                int i7 = i6 + i4;
                pj3 pj3Var = bl3Var.F0;
                if (pj3Var != null && bl3Var.H0) {
                    i5 = (int) ((1.0f - pj3Var.getCollapsedProgress()) * hm.L(81.0f));
                }
                return hm.L(48.0f) + i7 + i5;
            case 10:
                return hm.m;
            case 11:
            case 12:
            case 13:
                return 0;
            case 14:
                return hm.L(58.0f);
            case 15:
                return a.getCurrentActionBarHeight() + hm.m + ((int) (((kf8) obj).u0.W1.getAlpha() * photoViewer.W1.getEditTextHeight()));
            case 16:
                return 0;
            case 17:
                max2 = hm.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 18:
                return 0;
            case 19:
                return (int) (((z4b) obj).a + hm.L(58.0f));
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

    private final void C(v31 v31Var) {
    }

    private final void D(v31 v31Var) {
    }

    private final void E(v31 v31Var) {
    }

    private final void F(v31 v31Var) {
    }

    private final void G(v31 v31Var) {
    }

    private final void H(v31 v31Var) {
    }

    private final void I(v31 v31Var) {
    }

    private final void J(v31 v31Var) {
    }

    private final void K(v31 v31Var) {
    }

    private final void L(v31 v31Var) {
    }

    private final void M(v31 v31Var) {
    }

    private final void N(v31 v31Var) {
    }

    private final void O(v31 v31Var) {
    }

    private final void P(v31 v31Var) {
    }

    private final void Q(v31 v31Var) {
    }

    private final void R(v31 v31Var) {
    }

    private final void S(v31 v31Var) {
    }

    private final void T(v31 v31Var) {
    }

    private final void U(v31 v31Var) {
    }

    private final void V(v31 v31Var) {
    }

    private final void W(v31 v31Var) {
    }

    private final void X(v31 v31Var) {
    }

    private final void Y(v31 v31Var) {
    }

    private final void Z(v31 v31Var) {
    }

    private final void a0(v31 v31Var) {
    }

    private final void b0(v31 v31Var) {
    }

    private final void c0(v31 v31Var) {
    }

    private final void d0(v31 v31Var) {
    }

    private final void e0(v31 v31Var) {
    }

    private final void f0(v31 v31Var) {
    }

    private final void g0(v31 v31Var) {
    }

    private final void h0(v31 v31Var) {
    }

    private final void i(float f) {
    }

    private final void i0(v31 v31Var) {
    }

    private final void j(float f) {
    }

    private final void j0(v31 v31Var) {
    }

    private final void k(float f) {
    }

    private final void k0(v31 v31Var) {
    }

    private final void l(float f) {
    }

    private final void l0(v31 v31Var) {
    }

    private final void m(float f) {
    }

    private final void m0(v31 v31Var) {
    }

    private final void n(float f) {
    }

    private final void n0(v31 v31Var) {
    }

    private final void o(float f) {
    }

    private final void o0(v31 v31Var) {
    }

    private final void p(float f) {
    }

    private final void p0(v31 v31Var) {
    }

    private final void q(float f) {
    }

    private final void q0(v31 v31Var) {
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
