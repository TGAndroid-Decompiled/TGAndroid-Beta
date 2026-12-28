package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class rv1 extends n7 {
    public float a;
    public final yv1 b;

    public rv1(yv1 yv1Var) {
        this.b = yv1Var;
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
        yv1 yv1Var;
        yv1 yv1Var2 = this.b;
        if (!yv1Var2.Rd.f) {
            if (yv1Var2.N3 != null && yv1Var2.I1 != null) {
                View currentView = yv1Var2.J1.getCurrentView();
                if (currentView instanceof gw1) {
                    yv1Var = ((gw1) currentView).a;
                } else {
                    yv1Var = yv1Var2;
                }
                if (!yv1Var.Pd.f) {
                    yv1Var.Cc(true);
                    return false;
                }
                int currentPosition = yv1Var2.I1.a.getCurrentPosition();
                byte b = yv1Var2.K1;
                if (currentPosition != b) {
                    yv1Var2.I1.a.f(b, b);
                    return false;
                }
            } else if (yv1Var2.Pd.f) {
                yv1Var2.Cc(false);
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
        yv1 yv1Var = this.b;
        yv1Var.j6();
        if (yv1Var.H3 == null && yv1Var.I3 == null) {
            if (yv1Var.G3) {
                yv1Var.b2.getAdapter().U(null, 0, null, false, true);
                yv1Var.G3 = false;
                yv1Var.o0.P("", true);
            }
            r7 r7Var = yv1Var.o0;
            if (yv1Var.t8()) {
                i = 2131745430;
            } else {
                i = 2131745398;
            }
            r7Var.setSearchFieldHint(ki6.M0(i, null));
            yv1Var.l3.setVisibility(0);
            ImageView imageView = yv1Var.m3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            yv1Var.H3 = null;
            yv1Var.I3 = null;
            return;
        }
        ImageView imageView2 = yv1Var.m3;
        if (imageView2 != null) {
            imageView2.callOnClick();
        }
    }

    @Override
    public final void h() {
        int i;
        int i2;
        int i3;
        xa7 xa7Var;
        tub tubVar;
        yv1 yv1Var = this.b;
        yv1Var.L3 = false;
        yv1Var.wd();
        yv1Var.Jd();
        ImageView imageView = yv1Var.l3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = yv1Var.m3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (yv1Var.G3) {
            yv1Var.b2.getAdapter().U(null, 0, null, false, true);
            yv1Var.G3 = false;
        }
        yv1Var.b2.setReversed(false);
        yv1Var.b2.getAdapter().o0 = false;
        yv1Var.F5();
        yv1Var.H3 = null;
        yv1Var.I3 = null;
        yv1Var.N3 = null;
        r7 r7Var = yv1Var.o0;
        if (yv1Var.t8()) {
            i = 2131745430;
        } else {
            i = 2131745398;
        }
        r7Var.setSearchFieldHint(ki6.M0(i, null));
        yv1Var.o0.setSearchFieldCaption(null);
        yv1Var.Qd.a(false, true);
        yv1Var.Rd.a(false, true);
        if (yv1Var.e0.O0() && TextUtils.isEmpty(yv1Var.e0.getSlowModeTimer()) && (((tubVar = yv1Var.e) == null || pe2.q(tubVar)) && !yv1Var.q8())) {
            r7 r7Var2 = yv1Var.n0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            q6 q6Var = yv1Var.k0;
            if (q6Var != null) {
                q6Var.e(0);
            }
            us2 us2Var = yv1Var.j0;
            if (us2Var != null) {
                us2Var.b(true);
            }
            r7 r7Var3 = yv1Var.t0;
            if (r7Var3 != null && yv1Var.ta) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = yv1Var.u0;
            if (q6Var2 != null && yv1Var.ua) {
                q6Var2.e(8);
            }
            r7 r7Var4 = yv1Var.p0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = yv1Var.q0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
        } else {
            r7 r7Var6 = yv1Var.n0;
            if (r7Var6 != null) {
                r7Var6.setVisibility(0);
            }
            q6 q6Var3 = yv1Var.u0;
            if (q6Var3 != null && yv1Var.ua) {
                q6Var3.e(0);
            }
            r7 r7Var7 = yv1Var.p0;
            if (r7Var7 != null) {
                r7Var7.setVisibility(0);
            }
            r7 r7Var8 = yv1Var.t0;
            if (r7Var8 != null && yv1Var.ta) {
                r7Var8.setVisibility(0);
            }
            q6 q6Var4 = yv1Var.k0;
            if (q6Var4 != null) {
                q6Var4.e(8);
            }
            us2 us2Var2 = yv1Var.j0;
            if (us2Var2 != null) {
                us2Var2.b(false);
            }
        }
        if (yv1Var.J1 != null) {
            if (yv1Var.I1.a.getCurrentPosition() != 0) {
                yv1Var.I1.a.f(0, 0);
                yv1Var.L1 = true;
            } else {
                yv1Var.J1.h.clear();
            }
        }
        int i4 = yv1Var.k4;
        if (i4 == 3 || i4 == 8 || ((yv1Var.w4 == 0 && !n6f.B(yv1Var.f)) || ((xa7Var = yv1Var.q4) != null && xa7Var.R1() < 10))) {
            yv1Var.o0.setVisibility(8);
        }
        yv1Var.v0 = false;
        yv1Var.Wd();
        sy6 mediaDataController = yv1Var.getMediaDataController();
        mediaDataController.c1.clear();
        mediaDataController.d1.clear();
        mediaDataController.e1.clear();
        if (yv1Var.h4 == 3) {
            i3 = ((e) yv1Var).currentAccount;
            rl5.a(i3).b(3).a();
        } else {
            i2 = ((e) yv1Var).currentAccount;
            rl5 a = rl5.a(i2);
            a.b.a();
            a.c.a();
        }
        kj7 kj7Var = yv1Var.f4;
        if (kj7Var != null) {
            kj7Var.f();
        }
        yv1Var.ob();
        yv1Var.fd(false);
        yv1Var.zd(0, true);
        yv1Var.Zd(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new qv1(this, (byte) 2));
        ofFloat.setInterpolator(h63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        yv1Var.Pd.a(false, true);
        yv1Var.Id();
        yv1Var.J3 = null;
        yv1Var.Jd();
        yv1Var.wd();
        bt1 bt1Var = yv1Var.H1;
        if (bt1Var != null) {
            bt1Var.d.P(new b62((byte) 2));
            bt1Var.h = 0L;
            yv1Var.H1.g(false);
        }
        ps1 ps1Var = yv1Var.I1;
        if (ps1Var != null) {
            ps1Var.b(false);
        }
        yv1Var.Wb(false);
    }

    @Override
    public final void i() {
        ps1 ps1Var;
        int i;
        yv1 yv1Var = this.b;
        boolean z = true;
        yv1Var.L3 = true;
        yv1Var.wd();
        yv1Var.Jd();
        if (((yv1Var.w4 != 0 && yv1Var.k4 != 3) || n6f.B(yv1Var.f)) && !yv1Var.td) {
            yv1Var.Ma(null);
        }
        if (yv1Var.p5) {
            yv1Var.saveKeyboardPositionBeforeTransition();
            if (!yv1Var.yb) {
                Activity parentActivity = yv1Var.getParentActivity();
                i = ((e) yv1Var).classGuid;
                nm.a3(parentActivity, i);
            }
            nm.i3(new ep1(this, (byte) 13), 500L);
            ym5 ym5Var = yv1Var.z2;
            if (ym5Var != null) {
                ym5Var.f(true);
            }
            ym5 ym5Var2 = yv1Var.B2;
            if (ym5Var2 != null) {
                ym5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new qv1(this, (byte) 1));
        ofFloat.setInterpolator(h63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        bt1 bt1Var = yv1Var.H1;
        if (bt1Var != null) {
            if (yv1Var.yb || !bt1Var.a() || yv1Var.N3 != null) {
                z = false;
            }
            bt1Var.g(z);
        }
        if (yv1Var.N3 != null && (ps1Var = yv1Var.I1) != null) {
            int currentPosition = ps1Var.a.getCurrentPosition();
            byte b = yv1Var.K1;
            if (currentPosition != b) {
                yv1Var.I1.a.f(b, b);
            }
        }
    }

    @Override
    public final void j(km4 km4Var) {
        yv1 yv1Var = this.b;
        bt1 bt1Var = yv1Var.H1;
        if (bt1Var != null) {
            bt1Var.d.P(new b62((byte) 2));
            bt1Var.h = 0L;
        }
        yv1Var.J3 = null;
        yv1Var.Jd();
        yv1Var.wd();
        yv1Var.Wb(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        wie wieVar;
        yv1 yv1Var = this.b;
        boolean z = false;
        yv1Var.Gd(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = yv1Var.M3;
        }
        yv1Var.M3 = str;
        if (!TextUtils.isEmpty(str) && (yv1Var.M3.startsWith("$") || yv1Var.M3.startsWith("#"))) {
            yv1Var.k6();
            if (yv1Var.M3.contains("@")) {
                String str2 = yv1Var.M3;
                wieVar = ((e) yv1Var).resourceProvider;
                yv1Var.presentFragment(new il5(str2, wieVar));
                return;
            }
            if (yv1Var.N3 == null) {
                yv1Var.N3 = yv1Var.M3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new qv1(this, (byte) 0));
                ofFloat.setInterpolator(h63.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                bt1 bt1Var = yv1Var.H1;
                if (bt1Var != null) {
                    if (!yv1Var.yb && bt1Var.a() && yv1Var.N3 == null) {
                        z = true;
                    }
                    bt1Var.g(z);
                }
            }
            yv1Var.N3 = yv1Var.M3;
            yv1Var.k5(true);
            i2 = ((e) yv1Var).currentAccount;
            rl5.a(i2).c(yv1Var.N3);
            yv1Var.M1.f.O(true);
            View currentView = yv1Var.J1.getCurrentView();
            if (yv1Var.h4 == 3) {
                i4 = ((e) yv1Var).currentAccount;
                rl5.a(i4).b(3).a();
            } else {
                i3 = ((e) yv1Var).currentAccount;
                rl5 a = rl5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof gw1) {
                ((gw1) currentView).a.Kd(yv1Var.N3);
            }
            yv1Var.Id();
            yv1Var.w2.e(true, true);
            yv1Var.Cc(true);
            z = true;
        } else {
            yv1Var.N3 = null;
            ps1 ps1Var = yv1Var.I1;
            if (ps1Var != null) {
                ps1Var.b(false);
                yv1Var.Id();
            }
            ps1 ps1Var2 = yv1Var.I1;
            if (ps1Var2 != null && ps1Var2.a.getCurrentPosition() != 0) {
                yv1Var.I1.a.f(0, 0);
            }
        }
        ps1 ps1Var3 = yv1Var.I1;
        if (ps1Var3 != null) {
            ps1Var3.b(z);
        }
        sy6 mediaDataController = yv1Var.getMediaDataController();
        String str3 = yv1Var.M3;
        long j = yv1Var.q6;
        long j2 = yv1Var.i7;
        i = ((e) yv1Var).classGuid;
        mediaDataController.b2(str3, j, j2, i, 0, yv1Var.w4, false, yv1Var.H3, yv1Var.I3, true, yv1Var.J3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        yv1 yv1Var = this.b;
        fo0 fo0Var = yv1Var.Rd;
        if (yv1Var.N3 == null) {
            yv1Var.Cc(false);
        }
        yv1Var.j6();
        if (yv1Var.G3) {
            yv1Var.b2.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, yv1Var.R6, true, true);
        } else if (yv1Var.H3 == null && yv1Var.I3 == null && yv1Var.m3 != null && TextUtils.equals(editTextBoldCursor.getText(), ki6.M0(2131745328, null))) {
            yv1Var.m3.callOnClick();
        }
        if (yv1Var.N3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != fo0Var.f) {
                if (z) {
                    yv1Var.k6();
                }
                fo0Var.a(z, true);
                ms1 ms1Var = yv1Var.J1;
                if (ms1Var != null) {
                    ms1Var.E(0);
                }
                if (z) {
                    yv1Var.Cc(true);
                }
                yv1Var.fd(false);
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
