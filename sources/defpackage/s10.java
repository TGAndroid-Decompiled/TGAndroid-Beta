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
public final class s10 implements s11 {
    public final byte a;
    public final Object b;

    public s10(Object obj, byte b) {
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
                k91 k91Var = (k91) obj;
                k91Var.R = Math.max(0.0f, (f - k91Var.S) - k91Var.Q);
                k91Var.Z();
                return;
            case 4:
            case 5:
            case 6:
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.k0 = Math.max(0.0f, (f - contactsActivity.l0) - contactsActivity.j0);
                contactsActivity.c0();
                return;
            case 8:
                return;
            case 9:
                dk3 dk3Var = (dk3) obj;
                UndoView undoView = dk3Var.z0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    dk3Var.w1 = Math.max(0.0f, (f - dk3Var.m4) - dk3Var.p4);
                    dk3Var.t5();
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
    public final void c(w21 w21Var) {
        i88 i88Var;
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
                if (w21Var.a == 2 && (i88Var = ((s78) this.b).y.A1) != null) {
                    cfb cfbVar = ((teb) i88Var).d;
                    cfbVar.Y0 = false;
                    cfbVar.U();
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
        ef8 ef8Var;
        int M;
        float f;
        int[] iArr;
        int[] iArr2;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((w10) obj).e.x1.getHeight();
            case 1:
                rv0 rv0Var = (rv0) obj;
                if (!(rv0Var.getParent() instanceof n22)) {
                    return 0;
                }
                n22 n22Var = (n22) rv0Var.getParent();
                return (int) ((n22Var.getSwipeOffsetY() + n22Var.getOffsetY()) - n22Var.getTopActionBarOffsetY());
            case 2:
                return 0;
            case 3:
                k91 k91Var = (k91) obj;
                i2 = k91Var.S;
                i3 = k91Var.Q;
                break;
            case 4:
                return ((yh1) obj).P.getMeasuredHeight();
            case 5:
                cv1 cv1Var = (cv1) obj;
                tq1 tq1Var = cv1Var.w;
                if (i == 1) {
                    return 0;
                }
                if (i == 1313167187 && cv1Var.d1 != null) {
                    return Math.round(tq1Var.d() + gl.M(62.0f));
                }
                return Math.round(cv1Var.U.getInputBubbleHeight() + gl.M(16.0f) + cv1Var.t7(y3c.c) + tq1Var.d());
            case 6:
                return ((x52) obj).c.b.O() + gl.M(126.0f);
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.l0;
                i3 = contactsActivity.j0;
                break;
            case 8:
                return (int) ((n53) ((st) obj).c).v;
            case 9:
                dk3 dk3Var = (dk3) obj;
                if (dk3Var.a3 != 0) {
                    return gl.M(60.0f) + dk3Var.m4;
                }
                return dk3Var.E2();
            case 10:
                return 0;
            case 11:
                i3 = ((kk6) obj).P;
                i2 = gl.M(64.0f);
                break;
            case 12:
                i3 = jn6.X((jn6) obj).d;
                i2 = gl.M(72.0f);
                break;
            case 13:
                zn7 zn7Var = (zn7) obj;
                int i5 = zn7Var.G;
                if (zn7Var.u0()) {
                    i4 = 60;
                }
                return gl.M(i4 + 72) + i5;
            case 14:
                if (((s78) obj).y.h2) {
                    return 0;
                }
                return gl.M(64.0f);
            case 15:
                PhotoViewer photoViewer = ((af8) obj).o0;
                if (photoViewer.Q4) {
                    od8 od8Var = photoViewer.V1;
                    if (od8Var != null) {
                        i4 = od8Var.M.l;
                        if (od8Var.getVisibility() == 0 && ((ef8Var = photoViewer.d) == null || !ef8Var.z())) {
                            i4 = ck9.w(12.0f, photoViewer.V1.getEditTextHeight(), i4);
                        }
                    }
                    jo0 jo0Var = photoViewer.Q0;
                    if (jo0Var != null && jo0Var.getVisibility() == 0) {
                        od8 od8Var2 = photoViewer.V1;
                        if (od8Var2 == null || !od8Var2.M.c()) {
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
                ue5 ue5Var = photoViewer.m1;
                if (ue5Var != null && ue5Var.c()) {
                    if (gl.P1() || photoViewer.f0.getMeasuredHeight() > photoViewer.f0.getMeasuredWidth()) {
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
                    M = ((int) (((gl.M(52.0f) - profileActivity.y5.getTranslationY()) - (((1.0f - profileActivity.z5[1].getAlpha()) * gl.M(72.0f)) * profileActivity.O.b0(9, false))) - (((1.0f - profileActivity.z5[0].getAlpha()) * gl.M(72.0f)) * profileActivity.O.b0(8, true)))) + profileActivity.P6 + profileActivity.O6;
                }
                mt8 mt8Var = profileActivity.O;
                if (mt8Var != null && mt8Var.b0 != null) {
                    f = mt8Var.b0(14, false);
                } else {
                    f = 0.0f;
                }
                if (f > 0.0f) {
                    pia piaVar = profileActivity.O.b0;
                    View view = profileActivity.fragmentView;
                    FrameLayout frameLayout = piaVar.r;
                    if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                        view.getLocationInWindow(new int[2]);
                        frameLayout.getLocationInWindow(new int[2]);
                        i4 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + iArr[1]) - iArr2[1])));
                    }
                    return gl.V1(Math.min(1.0f, f), M, Math.max(M, i4));
                }
                return M;
            case 18:
                return ((k6a) obj).r.getPaddingBottom();
            case 19:
                return 0;
            case 20:
                FrameLayout frameLayout2 = ((i7b) obj).v1;
                if (frameLayout2 == null) {
                    return 0;
                }
                return frameLayout2.getHeight();
            case 21:
                i3 = ((jeb) obj).d1.getEditTextHeight();
                i2 = gl.M(12.0f);
                break;
            default:
                k2c k2cVar = (k2c) obj;
                ot8 ot8Var = k2cVar.p0;
                if (ot8Var == null || ot8Var.getVisibility() != 0) {
                    return 0;
                }
                return k2cVar.p0.getMeasuredHeight();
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
                if (((oy) this.b) != null) {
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
    public final void g(w21 w21Var) {
        ol0 c;
        i88 i88Var;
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
                a21 a21Var = w21Var.e;
                cv1 cv1Var = (cv1) obj;
                jl0 c2 = cv1Var.L.c(a21Var, null, true);
                boolean z = w21Var.l;
                av1 av1Var = cv1Var.Ca;
                if (z) {
                    c = new ol0(av1Var);
                    c.e = new rm0((byte) 25);
                    c.f(536870911, 536870911);
                    c.e(536870911, 536870911);
                    float O = gl.O(0.66f);
                    float O2 = gl.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.d(536870912, 536870912);
                    c.n = gl.M(6.0f);
                    c.r = gl.M(2.0f);
                } else {
                    c = awd.c(av1Var);
                }
                c2.q(c);
                if (w21Var.l) {
                    f = 24.0f;
                }
                c2.s(gl.M(f));
                a21Var.setCustomBackground(c2);
                return;
            case 6:
            case 7:
            case 8:
                return;
            case 9:
                UndoView[] undoViewArr = ((dk3) obj).z0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    return;
                }
                return;
            case 10:
                a21 a21Var2 = w21Var.e;
                ex4 ex4Var = (ex4) obj;
                jl0 c3 = ex4Var.o1.c(a21Var2, null, true);
                c3.q(awd.c(ex4Var.J0));
                c3.s(gl.M(16.0f));
                a21Var2.setCustomBackground(c3);
                return;
            case 11:
            case 12:
            case 13:
                return;
            case 14:
                if (w21Var.a == 2 && (i88Var = ((s78) obj).y.A1) != null) {
                    cfb cfbVar = ((teb) i88Var).d;
                    cfbVar.Y0 = true;
                    cfbVar.U();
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
                if (((oy) obj) != null) {
                    return 0;
                }
                return gl.m;
            case 3:
            case 4:
                return 0;
            case 5:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + gl.m;
                cv1 cv1Var = (cv1) obj;
                aVar = ((e) cv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) cv1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) cv1Var).actionBar;
                    i5 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i5);
                max2 = (int) Math.max(0.0f, cv1Var.R9);
                break;
            case 6:
            case 7:
            case 8:
                return 0;
            case 9:
                dk3 dk3Var = (dk3) obj;
                aVar4 = ((e) dk3Var).actionBar;
                if (aVar4 != null) {
                    aVar5 = ((e) dk3Var).actionBar;
                    i2 = aVar5.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                rj3 rj3Var = dk3Var.A0;
                if (rj3Var != null && rj3Var.getVisibility() == 0) {
                    i3 = dk3Var.A0.getMeasuredHeight();
                } else {
                    i3 = 0;
                }
                int i6 = i2 + i3;
                gk3 gk3Var = dk3Var.L1;
                if (gk3Var != null) {
                    i4 = gk3Var.getHeight();
                } else {
                    i4 = 0;
                }
                int i7 = i6 + i4;
                ri3 ri3Var = dk3Var.F0;
                if (ri3Var != null && dk3Var.H0) {
                    i5 = (int) ((1.0f - ri3Var.getCollapsedProgress()) * gl.M(81.0f));
                }
                return gl.M(48.0f) + i7 + i5;
            case 10:
                return gl.m;
            case 11:
            case 12:
            case 13:
                return 0;
            case 14:
                return gl.M(58.0f);
            case 15:
                return a.getCurrentActionBarHeight() + gl.m + ((int) (((af8) obj).o0.W1.getAlpha() * photoViewer.W1.getEditTextHeight()));
            case 16:
                return 0;
            case 17:
                max2 = gl.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 18:
                return 0;
            case 19:
                return (int) (((t4b) obj).a + gl.M(58.0f));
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

    private final void C(w21 w21Var) {
    }

    private final void D(w21 w21Var) {
    }

    private final void E(w21 w21Var) {
    }

    private final void F(w21 w21Var) {
    }

    private final void G(w21 w21Var) {
    }

    private final void H(w21 w21Var) {
    }

    private final void I(w21 w21Var) {
    }

    private final void J(w21 w21Var) {
    }

    private final void K(w21 w21Var) {
    }

    private final void L(w21 w21Var) {
    }

    private final void M(w21 w21Var) {
    }

    private final void N(w21 w21Var) {
    }

    private final void O(w21 w21Var) {
    }

    private final void P(w21 w21Var) {
    }

    private final void Q(w21 w21Var) {
    }

    private final void R(w21 w21Var) {
    }

    private final void S(w21 w21Var) {
    }

    private final void T(w21 w21Var) {
    }

    private final void U(w21 w21Var) {
    }

    private final void V(w21 w21Var) {
    }

    private final void W(w21 w21Var) {
    }

    private final void X(w21 w21Var) {
    }

    private final void Y(w21 w21Var) {
    }

    private final void Z(w21 w21Var) {
    }

    private final void a0(w21 w21Var) {
    }

    private final void b0(w21 w21Var) {
    }

    private final void c0(w21 w21Var) {
    }

    private final void d0(w21 w21Var) {
    }

    private final void e0(w21 w21Var) {
    }

    private final void f0(w21 w21Var) {
    }

    private final void g0(w21 w21Var) {
    }

    private final void h0(w21 w21Var) {
    }

    private final void i(float f) {
    }

    private final void i0(w21 w21Var) {
    }

    private final void j(float f) {
    }

    private final void j0(w21 w21Var) {
    }

    private final void k(float f) {
    }

    private final void k0(w21 w21Var) {
    }

    private final void l(float f) {
    }

    private final void l0(w21 w21Var) {
    }

    private final void m(float f) {
    }

    private final void m0(w21 w21Var) {
    }

    private final void n(float f) {
    }

    private final void n0(w21 w21Var) {
    }

    private final void o(float f) {
    }

    private final void o0(w21 w21Var) {
    }

    private final void p(float f) {
    }

    private final void p0(w21 w21Var) {
    }

    private final void q(float f) {
    }

    private final void q0(w21 w21Var) {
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
