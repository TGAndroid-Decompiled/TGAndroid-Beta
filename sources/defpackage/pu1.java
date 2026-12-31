package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class pu1 extends p7 {
    public float a;
    public final wu1 b;

    public pu1(wu1 wu1Var) {
        this.b = wu1Var;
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
        wu1 wu1Var;
        wu1 wu1Var2 = this.b;
        if (!wu1Var2.Rd.f) {
            if (wu1Var2.N3 != null && wu1Var2.I1 != null) {
                View currentView = wu1Var2.J1.getCurrentView();
                if (currentView instanceof ev1) {
                    wu1Var = ((ev1) currentView).a;
                } else {
                    wu1Var = wu1Var2;
                }
                if (!wu1Var.Pd.f) {
                    wu1Var.Ec(true);
                    return false;
                }
                int currentPosition = wu1Var2.I1.a.getCurrentPosition();
                byte b = wu1Var2.K1;
                if (currentPosition != b) {
                    wu1Var2.I1.a.f(b, b);
                    return false;
                }
            } else if (wu1Var2.Pd.f) {
                wu1Var2.Ec(false);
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
        wu1 wu1Var = this.b;
        wu1Var.j6();
        if (wu1Var.H3 == null && wu1Var.I3 == null) {
            if (wu1Var.G3) {
                wu1Var.b2.getAdapter().U(null, 0, null, false, true);
                wu1Var.G3 = false;
                wu1Var.o0.Q("", true);
            }
            t7 t7Var = wu1Var.o0;
            if (wu1Var.t8()) {
                i = 2131745397;
            } else {
                i = 2131745365;
            }
            t7Var.setSearchFieldHint(rf6.M0(i, null));
            wu1Var.l3.setVisibility(0);
            ImageView imageView = wu1Var.m3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            wu1Var.H3 = null;
            wu1Var.I3 = null;
            return;
        }
        ImageView imageView2 = wu1Var.m3;
        if (imageView2 != null) {
            imageView2.callOnClick();
        }
    }

    @Override
    public final void h() {
        int i;
        int i2;
        int i3;
        z77 z77Var;
        iqb iqbVar;
        wu1 wu1Var = this.b;
        wu1Var.L3 = false;
        wu1Var.yd();
        wu1Var.Ld();
        ImageView imageView = wu1Var.l3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = wu1Var.m3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (wu1Var.G3) {
            wu1Var.b2.getAdapter().U(null, 0, null, false, true);
            wu1Var.G3 = false;
        }
        wu1Var.b2.setReversed(false);
        wu1Var.b2.getAdapter().o0 = false;
        wu1Var.F5();
        wu1Var.H3 = null;
        wu1Var.I3 = null;
        wu1Var.N3 = null;
        t7 t7Var = wu1Var.o0;
        if (wu1Var.t8()) {
            i = 2131745397;
        } else {
            i = 2131745365;
        }
        t7Var.setSearchFieldHint(rf6.M0(i, null));
        wu1Var.o0.setSearchFieldCaption(null);
        wu1Var.Qd.a(false, true);
        wu1Var.Rd.a(false, true);
        if (wu1Var.e0.O0() && TextUtils.isEmpty(wu1Var.e0.getSlowModeTimer()) && (((iqbVar = wu1Var.e) == null || gd2.q(iqbVar)) && !wu1Var.q8())) {
            t7 t7Var2 = wu1Var.n0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            s6 s6Var = wu1Var.k0;
            if (s6Var != null) {
                s6Var.e(0);
            }
            fr2 fr2Var = wu1Var.j0;
            if (fr2Var != null) {
                fr2Var.b(true);
            }
            t7 t7Var3 = wu1Var.t0;
            if (t7Var3 != null && wu1Var.ta) {
                t7Var3.setVisibility(8);
            }
            s6 s6Var2 = wu1Var.u0;
            if (s6Var2 != null && wu1Var.ua) {
                s6Var2.e(8);
            }
            t7 t7Var4 = wu1Var.p0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = wu1Var.q0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
        } else {
            t7 t7Var6 = wu1Var.n0;
            if (t7Var6 != null) {
                t7Var6.setVisibility(0);
            }
            s6 s6Var3 = wu1Var.u0;
            if (s6Var3 != null && wu1Var.ua) {
                s6Var3.e(0);
            }
            t7 t7Var7 = wu1Var.p0;
            if (t7Var7 != null) {
                t7Var7.setVisibility(0);
            }
            t7 t7Var8 = wu1Var.t0;
            if (t7Var8 != null && wu1Var.ta) {
                t7Var8.setVisibility(0);
            }
            s6 s6Var4 = wu1Var.k0;
            if (s6Var4 != null) {
                s6Var4.e(8);
            }
            fr2 fr2Var2 = wu1Var.j0;
            if (fr2Var2 != null) {
                fr2Var2.b(false);
            }
        }
        if (wu1Var.J1 != null) {
            if (wu1Var.I1.a.getCurrentPosition() != 0) {
                wu1Var.I1.a.f(0, 0);
                wu1Var.L1 = true;
            } else {
                wu1Var.J1.h.clear();
            }
        }
        int i4 = wu1Var.k4;
        if (i4 == 3 || i4 == 8 || ((wu1Var.w4 == 0 && !iif.B(wu1Var.f)) || ((z77Var = wu1Var.q4) != null && z77Var.R1() < 10))) {
            wu1Var.o0.setVisibility(8);
        }
        wu1Var.v0 = false;
        wu1Var.Yd();
        cw6 mediaDataController = wu1Var.getMediaDataController();
        mediaDataController.c1.clear();
        mediaDataController.d1.clear();
        mediaDataController.e1.clear();
        if (wu1Var.h4 == 3) {
            i3 = ((e) wu1Var).currentAccount;
            qi5.a(i3).b(3).a();
        } else {
            i2 = ((e) wu1Var).currentAccount;
            qi5 a = qi5.a(i2);
            a.b.a();
            a.c.a();
        }
        kg7 kg7Var = wu1Var.f4;
        if (kg7Var != null) {
            kg7Var.f();
        }
        wu1Var.ob();
        wu1Var.hd(false);
        wu1Var.Bd(0, true);
        wu1Var.be(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new ou1(this, (byte) 2));
        ofFloat.setInterpolator(t43.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        wu1Var.Pd.a(false, true);
        wu1Var.Kd();
        wu1Var.J3 = null;
        wu1Var.Ld();
        wu1Var.yd();
        gs1 gs1Var = wu1Var.H1;
        if (gs1Var != null) {
            gs1Var.d.P(new y42((byte) 3));
            gs1Var.h = 0L;
            wu1Var.H1.g(false);
        }
        vr1 vr1Var = wu1Var.I1;
        if (vr1Var != null) {
            vr1Var.b(false);
        }
        wu1Var.Wb(false);
    }

    @Override
    public final void i() {
        vr1 vr1Var;
        int i;
        wu1 wu1Var = this.b;
        boolean z = true;
        wu1Var.L3 = true;
        wu1Var.yd();
        wu1Var.Ld();
        if (((wu1Var.w4 != 0 && wu1Var.k4 != 3) || iif.B(wu1Var.f)) && !wu1Var.td) {
            wu1Var.Ma(null);
        }
        if (wu1Var.p5) {
            wu1Var.saveKeyboardPositionBeforeTransition();
            if (!wu1Var.yb) {
                Activity parentActivity = wu1Var.getParentActivity();
                i = ((e) wu1Var).classGuid;
                pm.a3(parentActivity, i);
            }
            pm.i3(new ro1(this, (byte) 13), 500L);
            wj5 wj5Var = wu1Var.z2;
            if (wj5Var != null) {
                wj5Var.f(true);
            }
            wj5 wj5Var2 = wu1Var.B2;
            if (wj5Var2 != null) {
                wj5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new ou1(this, (byte) 1));
        ofFloat.setInterpolator(t43.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        gs1 gs1Var = wu1Var.H1;
        if (gs1Var != null) {
            if (wu1Var.yb || !gs1Var.a() || wu1Var.N3 != null) {
                z = false;
            }
            gs1Var.g(z);
        }
        if (wu1Var.N3 != null && (vr1Var = wu1Var.I1) != null) {
            int currentPosition = vr1Var.a.getCurrentPosition();
            byte b = wu1Var.K1;
            if (currentPosition != b) {
                wu1Var.I1.a.f(b, b);
            }
        }
    }

    @Override
    public final void j(yj4 yj4Var) {
        wu1 wu1Var = this.b;
        gs1 gs1Var = wu1Var.H1;
        if (gs1Var != null) {
            gs1Var.d.P(new y42((byte) 3));
            gs1Var.h = 0L;
        }
        wu1Var.J3 = null;
        wu1Var.Ld();
        wu1Var.yd();
        wu1Var.Wb(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        wue wueVar;
        wu1 wu1Var = this.b;
        boolean z = false;
        wu1Var.Id(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = wu1Var.M3;
        }
        wu1Var.M3 = str;
        if (!TextUtils.isEmpty(str) && (wu1Var.M3.startsWith("$") || wu1Var.M3.startsWith("#"))) {
            wu1Var.k6();
            if (wu1Var.M3.contains("@")) {
                String str2 = wu1Var.M3;
                wueVar = ((e) wu1Var).resourceProvider;
                wu1Var.presentFragment(new hi5(str2, wueVar));
                return;
            }
            if (wu1Var.N3 == null) {
                wu1Var.N3 = wu1Var.M3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new ou1(this, (byte) 0));
                ofFloat.setInterpolator(t43.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                gs1 gs1Var = wu1Var.H1;
                if (gs1Var != null) {
                    if (!wu1Var.yb && gs1Var.a() && wu1Var.N3 == null) {
                        z = true;
                    }
                    gs1Var.g(z);
                }
            }
            wu1Var.N3 = wu1Var.M3;
            wu1Var.k5(true);
            i2 = ((e) wu1Var).currentAccount;
            qi5.a(i2).c(wu1Var.N3);
            wu1Var.M1.f.O(true);
            View currentView = wu1Var.J1.getCurrentView();
            if (wu1Var.h4 == 3) {
                i4 = ((e) wu1Var).currentAccount;
                qi5.a(i4).b(3).a();
            } else {
                i3 = ((e) wu1Var).currentAccount;
                qi5 a = qi5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof ev1) {
                ((ev1) currentView).a.Md(wu1Var.N3);
            }
            wu1Var.Kd();
            wu1Var.w2.e(true, true);
            wu1Var.Ec(true);
            z = true;
        } else {
            wu1Var.N3 = null;
            vr1 vr1Var = wu1Var.I1;
            if (vr1Var != null) {
                vr1Var.b(false);
                wu1Var.Kd();
            }
            vr1 vr1Var2 = wu1Var.I1;
            if (vr1Var2 != null && vr1Var2.a.getCurrentPosition() != 0) {
                wu1Var.I1.a.f(0, 0);
            }
        }
        vr1 vr1Var3 = wu1Var.I1;
        if (vr1Var3 != null) {
            vr1Var3.b(z);
        }
        cw6 mediaDataController = wu1Var.getMediaDataController();
        String str3 = wu1Var.M3;
        long j = wu1Var.q6;
        long j2 = wu1Var.i7;
        i = ((e) wu1Var).classGuid;
        mediaDataController.b2(str3, j, j2, i, 0, wu1Var.w4, false, wu1Var.H3, wu1Var.I3, true, wu1Var.J3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        wu1 wu1Var = this.b;
        zn0 zn0Var = wu1Var.Rd;
        if (wu1Var.N3 == null) {
            wu1Var.Ec(false);
        }
        wu1Var.j6();
        if (wu1Var.G3) {
            wu1Var.b2.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, wu1Var.R6, true, true);
        } else if (wu1Var.H3 == null && wu1Var.I3 == null && wu1Var.m3 != null && TextUtils.equals(editTextBoldCursor.getText(), rf6.M0(2131745295, null))) {
            wu1Var.m3.callOnClick();
        }
        if (wu1Var.N3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != zn0Var.f) {
                if (z) {
                    wu1Var.k6();
                }
                zn0Var.a(z, true);
                tr1 tr1Var = wu1Var.J1;
                if (tr1Var != null) {
                    tr1Var.C(0);
                }
                if (z) {
                    wu1Var.Ec(true);
                }
                wu1Var.hd(false);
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
