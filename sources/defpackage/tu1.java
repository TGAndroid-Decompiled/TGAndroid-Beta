package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class tu1 extends n7 {
    public float a;
    public final cv1 b;

    public tu1(cv1 cv1Var) {
        this.b = cv1Var;
    }

    @Override
    public final boolean a() {
        if (this.b.J3 == null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        cv1 cv1Var;
        cv1 cv1Var2 = this.b;
        if (!cv1Var2.Ad.f) {
            if (cv1Var2.J3 != null && cv1Var2.E1 != null) {
                View currentView = cv1Var2.F1.getCurrentView();
                if (currentView instanceof kv1) {
                    cv1Var = ((kv1) currentView).a;
                } else {
                    cv1Var = cv1Var2;
                }
                if (!cv1Var.yd.f) {
                    cv1Var.mc(true);
                    return false;
                }
                int currentPosition = cv1Var2.E1.a.getCurrentPosition();
                byte b = cv1Var2.G1;
                if (currentPosition != b) {
                    cv1Var2.E1.a.e(b, b);
                    return false;
                }
            } else if (cv1Var2.yd.f) {
                cv1Var2.mc(false);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean d() {
        return this.b.C3;
    }

    @Override
    public final void f() {
        int i;
        cv1 cv1Var = this.b;
        cv1Var.b6();
        if (cv1Var.D3 == null && cv1Var.E3 == null) {
            if (cv1Var.C3) {
                cv1Var.X1.getAdapter().U(null, 0, null, false, true);
                cv1Var.C3 = false;
                cv1Var.k0.P("", true);
            }
            r7 r7Var = cv1Var.k0;
            if (cv1Var.h8()) {
                i = 2131745588;
            } else {
                i = 2131745556;
            }
            r7Var.setSearchFieldHint(xd6.M0(i, null));
            cv1Var.h3.setVisibility(0);
            ImageView imageView = cv1Var.i3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            cv1Var.D3 = null;
            cv1Var.E3 = null;
            return;
        }
        ImageView imageView2 = cv1Var.i3;
        if (imageView2 != null) {
            imageView2.callOnClick();
        }
    }

    @Override
    public final void h() {
        int i;
        int i2;
        int i3;
        a77 a77Var;
        TLRPC.Chat chat;
        cv1 cv1Var = this.b;
        cv1Var.H3 = false;
        cv1Var.cd();
        cv1Var.pd();
        ImageView imageView = cv1Var.h3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = cv1Var.i3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (cv1Var.C3) {
            cv1Var.X1.getAdapter().U(null, 0, null, false, true);
            cv1Var.C3 = false;
        }
        cv1Var.X1.setReversed(false);
        cv1Var.X1.getAdapter().l0 = false;
        cv1Var.x5();
        cv1Var.D3 = null;
        cv1Var.E3 = null;
        cv1Var.J3 = null;
        r7 r7Var = cv1Var.k0;
        if (cv1Var.h8()) {
            i = 2131745588;
        } else {
            i = 2131745556;
        }
        r7Var.setSearchFieldHint(xd6.M0(i, null));
        cv1Var.k0.setSearchFieldCaption(null);
        cv1Var.zd.a(false, true);
        cv1Var.Ad.a(false, true);
        if (cv1Var.a0.L0() && TextUtils.isEmpty(cv1Var.a0.getSlowModeTimer()) && (((chat = cv1Var.e) == null || gd2.q(chat)) && !cv1Var.e8())) {
            r7 r7Var2 = cv1Var.j0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            q6 q6Var = cv1Var.g0;
            if (q6Var != null) {
                q6Var.e(0);
            }
            ir2 ir2Var = cv1Var.f0;
            if (ir2Var != null) {
                ir2Var.b(true);
            }
            r7 r7Var3 = cv1Var.p0;
            if (r7Var3 != null && cv1Var.ja) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = cv1Var.q0;
            if (q6Var2 != null && cv1Var.ka) {
                q6Var2.e(8);
            }
            r7 r7Var4 = cv1Var.l0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = cv1Var.m0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
        } else {
            r7 r7Var6 = cv1Var.j0;
            if (r7Var6 != null) {
                r7Var6.setVisibility(0);
            }
            q6 q6Var3 = cv1Var.q0;
            if (q6Var3 != null && cv1Var.ka) {
                q6Var3.e(0);
            }
            r7 r7Var7 = cv1Var.l0;
            if (r7Var7 != null) {
                r7Var7.setVisibility(0);
            }
            r7 r7Var8 = cv1Var.p0;
            if (r7Var8 != null && cv1Var.ja) {
                r7Var8.setVisibility(0);
            }
            q6 q6Var4 = cv1Var.g0;
            if (q6Var4 != null) {
                q6Var4.e(8);
            }
            ir2 ir2Var2 = cv1Var.f0;
            if (ir2Var2 != null) {
                ir2Var2.b(false);
            }
        }
        if (cv1Var.F1 != null) {
            if (cv1Var.E1.a.getCurrentPosition() != 0) {
                cv1Var.E1.a.e(0, 0);
                cv1Var.H1 = true;
            } else {
                cv1Var.F1.h.clear();
            }
        }
        int i4 = cv1Var.g4;
        if (i4 == 3 || i4 == 8 || ((cv1Var.s4 == 0 && !jfc.B(cv1Var.f)) || ((a77Var = cv1Var.m4) != null && a77Var.M1() < 10))) {
            cv1Var.k0.setVisibility(8);
        }
        cv1Var.r0 = false;
        cv1Var.Cd();
        qu6 mediaDataController = cv1Var.getMediaDataController();
        mediaDataController.Z0.clear();
        mediaDataController.a1.clear();
        mediaDataController.b1.clear();
        if (cv1Var.d4 == 3) {
            i3 = ((e) cv1Var).currentAccount;
            fh5.a(i3).b(3).a();
        } else {
            i2 = ((e) cv1Var).currentAccount;
            fh5 a = fh5.a(i2);
            a.b.a();
            a.c.a();
        }
        if7 if7Var = cv1Var.b4;
        if (if7Var != null) {
            if7Var.f();
        }
        cv1Var.cb();
        cv1Var.Oc(false);
        cv1Var.fd(0, true);
        cv1Var.Fd(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new su1(this, (byte) 2));
        ofFloat.setInterpolator(v43.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        cv1Var.yd.a(false, true);
        cv1Var.od();
        cv1Var.F3 = null;
        cv1Var.pd();
        cv1Var.cd();
        bs1 bs1Var = cv1Var.D1;
        if (bs1Var != null) {
            bs1Var.d.N(new y42((byte) 2));
            bs1Var.h = 0L;
            cv1Var.D1.g(false);
        }
        mr1 mr1Var = cv1Var.E1;
        if (mr1Var != null) {
            mr1Var.b(false);
        }
        cv1Var.Ib(false);
    }

    @Override
    public final void i() {
        mr1 mr1Var;
        int i;
        cv1 cv1Var = this.b;
        boolean z = true;
        cv1Var.H3 = true;
        cv1Var.cd();
        cv1Var.pd();
        if (((cv1Var.s4 != 0 && cv1Var.g4 != 3) || jfc.B(cv1Var.f)) && !cv1Var.cd) {
            cv1Var.Aa(null);
        }
        if (cv1Var.k5) {
            cv1Var.saveKeyboardPositionBeforeTransition();
            if (!cv1Var.ob) {
                Activity parentActivity = cv1Var.getParentActivity();
                i = ((e) cv1Var).classGuid;
                hl.W2(parentActivity, i);
            }
            hl.e3(new io1(this, (byte) 10), 500L);
            ni5 ni5Var = cv1Var.v2;
            if (ni5Var != null) {
                ni5Var.f(true);
            }
            ni5 ni5Var2 = cv1Var.x2;
            if (ni5Var2 != null) {
                ni5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new su1(this, (byte) 1));
        ofFloat.setInterpolator(v43.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        bs1 bs1Var = cv1Var.D1;
        if (bs1Var != null) {
            if (cv1Var.ob || !bs1Var.a() || cv1Var.J3 != null) {
                z = false;
            }
            bs1Var.g(z);
        }
        if (cv1Var.J3 != null && (mr1Var = cv1Var.E1) != null) {
            int currentPosition = mr1Var.a.getCurrentPosition();
            byte b = cv1Var.G1;
            if (currentPosition != b) {
                cv1Var.E1.a.e(b, b);
            }
        }
    }

    @Override
    public final void j(ti4 ti4Var) {
        cv1 cv1Var = this.b;
        bs1 bs1Var = cv1Var.D1;
        if (bs1Var != null) {
            bs1Var.d.N(new y42((byte) 2));
            bs1Var.h = 0L;
        }
        cv1Var.F3 = null;
        cv1Var.pd();
        cv1Var.cd();
        cv1Var.Ib(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        trb trbVar;
        cv1 cv1Var = this.b;
        boolean z = false;
        cv1Var.md(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = cv1Var.I3;
        }
        cv1Var.I3 = str;
        if (!TextUtils.isEmpty(str) && (cv1Var.I3.startsWith("$") || cv1Var.I3.startsWith("#"))) {
            cv1Var.c6();
            if (cv1Var.I3.contains("@")) {
                String str2 = cv1Var.I3;
                trbVar = ((e) cv1Var).resourceProvider;
                cv1Var.presentFragment(new wg5(str2, trbVar));
                return;
            }
            if (cv1Var.J3 == null) {
                cv1Var.J3 = cv1Var.I3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new su1(this, (byte) 0));
                ofFloat.setInterpolator(v43.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                bs1 bs1Var = cv1Var.D1;
                if (bs1Var != null) {
                    if (!cv1Var.ob && bs1Var.a() && cv1Var.J3 == null) {
                        z = true;
                    }
                    bs1Var.g(z);
                }
            }
            cv1Var.J3 = cv1Var.I3;
            cv1Var.c5(true);
            i2 = ((e) cv1Var).currentAccount;
            fh5.a(i2).c(cv1Var.J3);
            cv1Var.I1.f.O(true);
            View currentView = cv1Var.F1.getCurrentView();
            if (cv1Var.d4 == 3) {
                i4 = ((e) cv1Var).currentAccount;
                fh5.a(i4).b(3).a();
            } else {
                i3 = ((e) cv1Var).currentAccount;
                fh5 a = fh5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof kv1) {
                ((kv1) currentView).a.qd(cv1Var.J3);
            }
            cv1Var.od();
            cv1Var.s2.e(true, true);
            cv1Var.mc(true);
            z = true;
        } else {
            cv1Var.J3 = null;
            mr1 mr1Var = cv1Var.E1;
            if (mr1Var != null) {
                mr1Var.b(false);
                cv1Var.od();
            }
            mr1 mr1Var2 = cv1Var.E1;
            if (mr1Var2 != null && mr1Var2.a.getCurrentPosition() != 0) {
                cv1Var.E1.a.e(0, 0);
            }
        }
        mr1 mr1Var3 = cv1Var.E1;
        if (mr1Var3 != null) {
            mr1Var3.b(z);
        }
        qu6 mediaDataController = cv1Var.getMediaDataController();
        String str3 = cv1Var.I3;
        long j = cv1Var.l6;
        long j2 = cv1Var.d7;
        i = ((e) cv1Var).classGuid;
        mediaDataController.a2(str3, j, j2, i, 0, cv1Var.s4, false, cv1Var.D3, cv1Var.E3, true, cv1Var.F3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        cv1 cv1Var = this.b;
        fm0 fm0Var = cv1Var.Ad;
        if (cv1Var.J3 == null) {
            cv1Var.mc(false);
        }
        cv1Var.b6();
        if (cv1Var.C3) {
            cv1Var.X1.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, cv1Var.M6, true, true);
        } else if (cv1Var.D3 == null && cv1Var.E3 == null && cv1Var.i3 != null && TextUtils.equals(editTextBoldCursor.getText(), xd6.M0(2131745486, null))) {
            cv1Var.i3.callOnClick();
        }
        if (cv1Var.J3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != fm0Var.f) {
                if (z) {
                    cv1Var.c6();
                }
                fm0Var.a(z, true);
                kr1 kr1Var = cv1Var.F1;
                if (kr1Var != null) {
                    kr1Var.F(0);
                }
                if (z) {
                    cv1Var.mc(true);
                }
                cv1Var.Oc(false);
            }
        }
    }

    @Override
    public final boolean m() {
        if (this.b.J3 == null) {
            return true;
        }
        return false;
    }
}
