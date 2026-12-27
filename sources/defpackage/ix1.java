package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ix1 extends p7 {
    public float a;
    public final rx1 b;

    public ix1(rx1 rx1Var) {
        this.b = rx1Var;
    }

    @Override
    public final boolean a() {
        if (this.b.N3 == null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        rx1 rx1Var;
        rx1 rx1Var2 = this.b;
        if (!rx1Var2.Rd.f) {
            if (rx1Var2.N3 != null && rx1Var2.I1 != null) {
                View currentView = rx1Var2.J1.getCurrentView();
                if (currentView instanceof ay1) {
                    rx1Var = ((ay1) currentView).a;
                } else {
                    rx1Var = rx1Var2;
                }
                if (!rx1Var.Pd.f) {
                    rx1Var.Cc(true);
                    return false;
                }
                int currentPosition = rx1Var2.I1.a.getCurrentPosition();
                byte b = rx1Var2.K1;
                if (currentPosition != b) {
                    rx1Var2.I1.a.f(b, b);
                    return false;
                }
            } else if (rx1Var2.Pd.f) {
                rx1Var2.Cc(false);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean d() {
        return this.b.G3;
    }

    @Override
    public final void f() {
        int i;
        rx1 rx1Var = this.b;
        rx1Var.j6();
        if (rx1Var.H3 == null && rx1Var.I3 == null) {
            if (rx1Var.G3) {
                rx1Var.b2.getAdapter().U(null, 0, null, false, true);
                rx1Var.G3 = false;
                rx1Var.o0.P("", true);
            }
            t7 t7Var = rx1Var.o0;
            if (rx1Var.t8()) {
                i = 2131745430;
            } else {
                i = 2131745398;
            }
            t7Var.setSearchFieldHint(qo6.M0(i, null));
            rx1Var.l3.setVisibility(0);
            ImageView imageView = rx1Var.m3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            rx1Var.H3 = null;
            rx1Var.I3 = null;
            return;
        }
        ImageView imageView2 = rx1Var.m3;
        if (imageView2 != null) {
            imageView2.callOnClick();
        }
    }

    @Override
    public final void h() {
        int i;
        int i2;
        int i3;
        vh7 vh7Var;
        TLRPC.Chat chat;
        rx1 rx1Var = this.b;
        rx1Var.L3 = false;
        rx1Var.wd();
        rx1Var.Jd();
        ImageView imageView = rx1Var.l3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = rx1Var.m3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (rx1Var.G3) {
            rx1Var.b2.getAdapter().U(null, 0, null, false, true);
            rx1Var.G3 = false;
        }
        rx1Var.b2.setReversed(false);
        rx1Var.b2.getAdapter().o0 = false;
        rx1Var.F5();
        rx1Var.H3 = null;
        rx1Var.I3 = null;
        rx1Var.N3 = null;
        t7 t7Var = rx1Var.o0;
        if (rx1Var.t8()) {
            i = 2131745430;
        } else {
            i = 2131745398;
        }
        t7Var.setSearchFieldHint(qo6.M0(i, null));
        rx1Var.o0.setSearchFieldCaption(null);
        rx1Var.Qd.a(false, true);
        rx1Var.Rd.a(false, true);
        if (rx1Var.e0.O0() && TextUtils.isEmpty(rx1Var.e0.getSlowModeTimer()) && (((chat = rx1Var.e) == null || yg2.q(chat)) && !rx1Var.q8())) {
            t7 t7Var2 = rx1Var.n0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = rx1Var.k0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            jv2 jv2Var = rx1Var.j0;
            if (jv2Var != null) {
                jv2Var.b(true);
            }
            t7 t7Var3 = rx1Var.t0;
            if (t7Var3 != null && rx1Var.ta) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = rx1Var.u0;
            if (r6Var2 != null && rx1Var.ua) {
                r6Var2.e(8);
            }
            t7 t7Var4 = rx1Var.p0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = rx1Var.q0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
        } else {
            t7 t7Var6 = rx1Var.n0;
            if (t7Var6 != null) {
                t7Var6.setVisibility(0);
            }
            r6 r6Var3 = rx1Var.u0;
            if (r6Var3 != null && rx1Var.ua) {
                r6Var3.e(0);
            }
            t7 t7Var7 = rx1Var.p0;
            if (t7Var7 != null) {
                t7Var7.setVisibility(0);
            }
            t7 t7Var8 = rx1Var.t0;
            if (t7Var8 != null && rx1Var.ta) {
                t7Var8.setVisibility(0);
            }
            r6 r6Var4 = rx1Var.k0;
            if (r6Var4 != null) {
                r6Var4.e(8);
            }
            jv2 jv2Var2 = rx1Var.j0;
            if (jv2Var2 != null) {
                jv2Var2.b(false);
            }
        }
        if (rx1Var.J1 != null) {
            if (rx1Var.I1.a.getCurrentPosition() != 0) {
                rx1Var.I1.a.f(0, 0);
                rx1Var.L1 = true;
            } else {
                rx1Var.J1.h.clear();
            }
        }
        int i4 = rx1Var.k4;
        if (i4 == 3 || i4 == 8 || ((rx1Var.w4 == 0 && !zfe.B(rx1Var.f)) || ((vh7Var = rx1Var.q4) != null && vh7Var.Q1() < 10))) {
            rx1Var.o0.setVisibility(8);
        }
        rx1Var.v0 = false;
        rx1Var.Wd();
        q57 mediaDataController = rx1Var.getMediaDataController();
        mediaDataController.c1.clear();
        mediaDataController.d1.clear();
        mediaDataController.e1.clear();
        if (rx1Var.h4 == 3) {
            i3 = ((e) rx1Var).currentAccount;
            fr5.a(i3).b(3).a();
        } else {
            i2 = ((e) rx1Var).currentAccount;
            fr5 a = fr5.a(i2);
            a.b.a();
            a.c.a();
        }
        oq7 oq7Var = rx1Var.f4;
        if (oq7Var != null) {
            oq7Var.f();
        }
        rx1Var.ob();
        rx1Var.fd(false);
        rx1Var.zd(0, true);
        rx1Var.Zd(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new hx1(this, (byte) 2));
        ofFloat.setInterpolator(d93.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        rx1Var.Pd.a(false, true);
        rx1Var.Id();
        rx1Var.J3 = null;
        rx1Var.Jd();
        rx1Var.wd();
        pu1 pu1Var = rx1Var.H1;
        if (pu1Var != null) {
            pu1Var.d.P(new b82((byte) 2));
            pu1Var.h = 0L;
            rx1Var.H1.g(false);
        }
        cu1 cu1Var = rx1Var.I1;
        if (cu1Var != null) {
            cu1Var.b(false);
        }
        rx1Var.Wb(false);
    }

    @Override
    public final void i() {
        cu1 cu1Var;
        int i;
        rx1 rx1Var = this.b;
        boolean z = true;
        rx1Var.L3 = true;
        rx1Var.wd();
        rx1Var.Jd();
        if (((rx1Var.w4 != 0 && rx1Var.k4 != 3) || zfe.B(rx1Var.f)) && !rx1Var.td) {
            rx1Var.Ma(null);
        }
        if (rx1Var.p5) {
            rx1Var.saveKeyboardPositionBeforeTransition();
            if (!rx1Var.yb) {
                Activity parentActivity = rx1Var.getParentActivity();
                i = ((e) rx1Var).classGuid;
                an.a3(parentActivity, i);
            }
            an.i3(new tq1(this, (byte) 13), 500L);
            ns5 ns5Var = rx1Var.z2;
            if (ns5Var != null) {
                ns5Var.f(true);
            }
            ns5 ns5Var2 = rx1Var.B2;
            if (ns5Var2 != null) {
                ns5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new hx1(this, (byte) 1));
        ofFloat.setInterpolator(d93.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        pu1 pu1Var = rx1Var.H1;
        if (pu1Var != null) {
            if (rx1Var.yb || !pu1Var.a() || rx1Var.N3 != null) {
                z = false;
            }
            pu1Var.g(z);
        }
        if (rx1Var.N3 != null && (cu1Var = rx1Var.I1) != null) {
            int currentPosition = cu1Var.a.getCurrentPosition();
            byte b = rx1Var.K1;
            if (currentPosition != b) {
                rx1Var.I1.a.f(b, b);
            }
        }
    }

    @Override
    public final void j(eq4 eq4Var) {
        rx1 rx1Var = this.b;
        pu1 pu1Var = rx1Var.H1;
        if (pu1Var != null) {
            pu1Var.d.P(new b82((byte) 2));
            pu1Var.h = 0L;
        }
        rx1Var.J3 = null;
        rx1Var.Jd();
        rx1Var.wd();
        rx1Var.Wb(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        krd krdVar;
        rx1 rx1Var = this.b;
        boolean z = false;
        rx1Var.Gd(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = rx1Var.M3;
        }
        rx1Var.M3 = str;
        if (!TextUtils.isEmpty(str) && (rx1Var.M3.startsWith("$") || rx1Var.M3.startsWith("#"))) {
            rx1Var.k6();
            if (rx1Var.M3.contains("@")) {
                String str2 = rx1Var.M3;
                krdVar = ((e) rx1Var).resourceProvider;
                rx1Var.presentFragment(new wq5(str2, krdVar));
                return;
            }
            if (rx1Var.N3 == null) {
                rx1Var.N3 = rx1Var.M3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new hx1(this, (byte) 0));
                ofFloat.setInterpolator(d93.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                pu1 pu1Var = rx1Var.H1;
                if (pu1Var != null) {
                    if (!rx1Var.yb && pu1Var.a() && rx1Var.N3 == null) {
                        z = true;
                    }
                    pu1Var.g(z);
                }
            }
            rx1Var.N3 = rx1Var.M3;
            rx1Var.k5(true);
            i2 = ((e) rx1Var).currentAccount;
            fr5.a(i2).c(rx1Var.N3);
            rx1Var.M1.f.O(true);
            View currentView = rx1Var.J1.getCurrentView();
            if (rx1Var.h4 == 3) {
                i4 = ((e) rx1Var).currentAccount;
                fr5.a(i4).b(3).a();
            } else {
                i3 = ((e) rx1Var).currentAccount;
                fr5 a = fr5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof ay1) {
                ((ay1) currentView).a.Kd(rx1Var.N3);
            }
            rx1Var.Id();
            rx1Var.w2.e(true, true);
            rx1Var.Cc(true);
            z = true;
        } else {
            rx1Var.N3 = null;
            cu1 cu1Var = rx1Var.I1;
            if (cu1Var != null) {
                cu1Var.b(false);
                rx1Var.Id();
            }
            cu1 cu1Var2 = rx1Var.I1;
            if (cu1Var2 != null && cu1Var2.a.getCurrentPosition() != 0) {
                rx1Var.I1.a.f(0, 0);
            }
        }
        cu1 cu1Var3 = rx1Var.I1;
        if (cu1Var3 != null) {
            cu1Var3.b(z);
        }
        q57 mediaDataController = rx1Var.getMediaDataController();
        String str3 = rx1Var.M3;
        long j = rx1Var.q6;
        long j2 = rx1Var.i7;
        i = ((e) rx1Var).classGuid;
        mediaDataController.b2(str3, j, j2, i, 0, rx1Var.w4, false, rx1Var.H3, rx1Var.I3, true, rx1Var.J3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        rx1 rx1Var = this.b;
        bp0 bp0Var = rx1Var.Rd;
        if (rx1Var.N3 == null) {
            rx1Var.Cc(false);
        }
        rx1Var.j6();
        if (rx1Var.G3) {
            rx1Var.b2.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, rx1Var.R6, true, true);
        } else if (rx1Var.H3 == null && rx1Var.I3 == null && rx1Var.m3 != null && TextUtils.equals(editTextBoldCursor.getText(), qo6.M0(2131745328, null))) {
            rx1Var.m3.callOnClick();
        }
        if (rx1Var.N3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != bp0Var.f) {
                if (z) {
                    rx1Var.k6();
                }
                bp0Var.a(z, true);
                zt1 zt1Var = rx1Var.J1;
                if (zt1Var != null) {
                    zt1Var.E(0);
                }
                if (z) {
                    rx1Var.Cc(true);
                }
                rx1Var.fd(false);
            }
        }
    }

    @Override
    public final boolean m() {
        if (this.b.N3 == null) {
            return true;
        }
        return false;
    }
}
