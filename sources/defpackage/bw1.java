package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class bw1 extends p7 {
    public float a;
    public final kw1 b;

    public bw1(kw1 kw1Var) {
        this.b = kw1Var;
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
        kw1 kw1Var;
        kw1 kw1Var2 = this.b;
        if (!kw1Var2.Fd.f) {
            if (kw1Var2.J3 != null && kw1Var2.E1 != null) {
                View currentView = kw1Var2.F1.getCurrentView();
                if (currentView instanceof sw1) {
                    kw1Var = ((sw1) currentView).a;
                } else {
                    kw1Var = kw1Var2;
                }
                if (!kw1Var.Dd.f) {
                    kw1Var.oc(true);
                    return false;
                }
                int currentPosition = kw1Var2.E1.a.getCurrentPosition();
                byte b = kw1Var2.G1;
                if (currentPosition != b) {
                    kw1Var2.E1.a.e(b, b);
                    return false;
                }
            } else if (kw1Var2.Dd.f) {
                kw1Var2.oc(false);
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
        kw1 kw1Var = this.b;
        kw1Var.c6();
        if (kw1Var.D3 == null && kw1Var.E3 == null) {
            if (kw1Var.C3) {
                kw1Var.X1.getAdapter().U(null, 0, null, false, true);
                kw1Var.C3 = false;
                kw1Var.k0.P("", true);
            }
            t7 t7Var = kw1Var.k0;
            if (kw1Var.i8()) {
                i = 2131745532;
            } else {
                i = 2131745500;
            }
            t7Var.setSearchFieldHint(kh6.M0(i, null));
            kw1Var.h3.setVisibility(0);
            ImageView imageView = kw1Var.i3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            kw1Var.D3 = null;
            kw1Var.E3 = null;
            return;
        }
        ImageView imageView2 = kw1Var.i3;
        if (imageView2 != null) {
            imageView2.callOnClick();
        }
    }

    @Override
    public final void h() {
        int i;
        int i2;
        int i3;
        pa7 pa7Var;
        TLRPC.Chat chat;
        kw1 kw1Var = this.b;
        kw1Var.H3 = false;
        kw1Var.fd();
        kw1Var.sd();
        ImageView imageView = kw1Var.h3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = kw1Var.i3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (kw1Var.C3) {
            kw1Var.X1.getAdapter().U(null, 0, null, false, true);
            kw1Var.C3 = false;
        }
        kw1Var.X1.setReversed(false);
        kw1Var.X1.getAdapter().l0 = false;
        kw1Var.y5();
        kw1Var.D3 = null;
        kw1Var.E3 = null;
        kw1Var.J3 = null;
        t7 t7Var = kw1Var.k0;
        if (kw1Var.i8()) {
            i = 2131745532;
        } else {
            i = 2131745500;
        }
        t7Var.setSearchFieldHint(kh6.M0(i, null));
        kw1Var.k0.setSearchFieldCaption(null);
        kw1Var.Ed.a(false, true);
        kw1Var.Fd.a(false, true);
        if (kw1Var.a0.K0() && TextUtils.isEmpty(kw1Var.a0.getSlowModeTimer()) && (((chat = kw1Var.e) == null || we2.q(chat)) && !kw1Var.f8())) {
            t7 t7Var2 = kw1Var.j0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = kw1Var.g0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            ys2 ys2Var = kw1Var.f0;
            if (ys2Var != null) {
                ys2Var.b(true);
            }
            t7 t7Var3 = kw1Var.p0;
            if (t7Var3 != null && kw1Var.ja) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = kw1Var.q0;
            if (r6Var2 != null && kw1Var.ka) {
                r6Var2.e(8);
            }
            t7 t7Var4 = kw1Var.l0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = kw1Var.m0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
        } else {
            t7 t7Var6 = kw1Var.j0;
            if (t7Var6 != null) {
                t7Var6.setVisibility(0);
            }
            r6 r6Var3 = kw1Var.q0;
            if (r6Var3 != null && kw1Var.ka) {
                r6Var3.e(0);
            }
            t7 t7Var7 = kw1Var.l0;
            if (t7Var7 != null) {
                t7Var7.setVisibility(0);
            }
            t7 t7Var8 = kw1Var.p0;
            if (t7Var8 != null && kw1Var.ja) {
                t7Var8.setVisibility(0);
            }
            r6 r6Var4 = kw1Var.g0;
            if (r6Var4 != null) {
                r6Var4.e(8);
            }
            ys2 ys2Var2 = kw1Var.f0;
            if (ys2Var2 != null) {
                ys2Var2.b(false);
            }
        }
        if (kw1Var.F1 != null) {
            if (kw1Var.E1.a.getCurrentPosition() != 0) {
                kw1Var.E1.a.e(0, 0);
                kw1Var.H1 = true;
            } else {
                kw1Var.F1.h.clear();
            }
        }
        int i4 = kw1Var.g4;
        if (i4 == 3 || i4 == 8 || ((kw1Var.s4 == 0 && !bkc.B(kw1Var.f)) || ((pa7Var = kw1Var.m4) != null && pa7Var.N1() < 10))) {
            kw1Var.k0.setVisibility(8);
        }
        kw1Var.r0 = false;
        kw1Var.Fd();
        dy6 mediaDataController = kw1Var.getMediaDataController();
        mediaDataController.Z0.clear();
        mediaDataController.a1.clear();
        mediaDataController.b1.clear();
        if (kw1Var.d4 == 3) {
            i3 = ((e) kw1Var).currentAccount;
            qk5.a(i3).b(3).a();
        } else {
            i2 = ((e) kw1Var).currentAccount;
            qk5 a = qk5.a(i2);
            a.b.a();
            a.c.a();
        }
        bj7 bj7Var = kw1Var.b4;
        if (bj7Var != null) {
            bj7Var.f();
        }
        kw1Var.db();
        kw1Var.Qc(false);
        kw1Var.id(0, true);
        kw1Var.Id(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new aw1(this, (byte) 2));
        ofFloat.setInterpolator(t63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        kw1Var.Dd.a(false, true);
        kw1Var.rd();
        kw1Var.F3 = null;
        kw1Var.sd();
        kw1Var.fd();
        kt1 kt1Var = kw1Var.D1;
        if (kt1Var != null) {
            kt1Var.d.N(new m62((byte) 2));
            kt1Var.h = 0L;
            kw1Var.D1.g(false);
        }
        vs1 vs1Var = kw1Var.E1;
        if (vs1Var != null) {
            vs1Var.b(false);
        }
        kw1Var.Kb(false);
    }

    @Override
    public final void i() {
        vs1 vs1Var;
        int i;
        kw1 kw1Var = this.b;
        boolean z = true;
        kw1Var.H3 = true;
        kw1Var.fd();
        kw1Var.sd();
        if (((kw1Var.s4 != 0 && kw1Var.g4 != 3) || bkc.B(kw1Var.f)) && !kw1Var.hd) {
            kw1Var.Ba(null);
        }
        if (kw1Var.k5) {
            kw1Var.saveKeyboardPositionBeforeTransition();
            if (!kw1Var.ob) {
                Activity parentActivity = kw1Var.getParentActivity();
                i = ((e) kw1Var).classGuid;
                bm.Y2(parentActivity, i);
            }
            bm.g3(new wj1(this, (byte) 14), 500L);
            yl5 yl5Var = kw1Var.v2;
            if (yl5Var != null) {
                yl5Var.f(true);
            }
            yl5 yl5Var2 = kw1Var.x2;
            if (yl5Var2 != null) {
                yl5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new aw1(this, (byte) 1));
        ofFloat.setInterpolator(t63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        kt1 kt1Var = kw1Var.D1;
        if (kt1Var != null) {
            if (kw1Var.ob || !kt1Var.a() || kw1Var.J3 != null) {
                z = false;
            }
            kt1Var.g(z);
        }
        if (kw1Var.J3 != null && (vs1Var = kw1Var.E1) != null) {
            int currentPosition = vs1Var.a.getCurrentPosition();
            byte b = kw1Var.G1;
            if (currentPosition != b) {
                kw1Var.E1.a.e(b, b);
            }
        }
    }

    @Override
    public final void j(bl4 bl4Var) {
        kw1 kw1Var = this.b;
        kt1 kt1Var = kw1Var.D1;
        if (kt1Var != null) {
            kt1Var.d.N(new m62((byte) 2));
            kt1Var.h = 0L;
        }
        kw1Var.F3 = null;
        kw1Var.sd();
        kw1Var.fd();
        kw1Var.Kb(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        iwb iwbVar;
        kw1 kw1Var = this.b;
        boolean z = false;
        kw1Var.pd(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = kw1Var.I3;
        }
        kw1Var.I3 = str;
        if (!TextUtils.isEmpty(str) && (kw1Var.I3.startsWith("$") || kw1Var.I3.startsWith("#"))) {
            kw1Var.d6();
            if (kw1Var.I3.contains("@")) {
                String str2 = kw1Var.I3;
                iwbVar = ((e) kw1Var).resourceProvider;
                kw1Var.presentFragment(new hk5(str2, iwbVar));
                return;
            }
            if (kw1Var.J3 == null) {
                kw1Var.J3 = kw1Var.I3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new aw1(this, (byte) 0));
                ofFloat.setInterpolator(t63.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                kt1 kt1Var = kw1Var.D1;
                if (kt1Var != null) {
                    if (!kw1Var.ob && kt1Var.a() && kw1Var.J3 == null) {
                        z = true;
                    }
                    kt1Var.g(z);
                }
            }
            kw1Var.J3 = kw1Var.I3;
            kw1Var.d5(true);
            i2 = ((e) kw1Var).currentAccount;
            qk5.a(i2).c(kw1Var.J3);
            kw1Var.I1.f.O(true);
            View currentView = kw1Var.F1.getCurrentView();
            if (kw1Var.d4 == 3) {
                i4 = ((e) kw1Var).currentAccount;
                qk5.a(i4).b(3).a();
            } else {
                i3 = ((e) kw1Var).currentAccount;
                qk5 a = qk5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof sw1) {
                ((sw1) currentView).a.td(kw1Var.J3);
            }
            kw1Var.rd();
            kw1Var.s2.e(true, true);
            kw1Var.oc(true);
            z = true;
        } else {
            kw1Var.J3 = null;
            vs1 vs1Var = kw1Var.E1;
            if (vs1Var != null) {
                vs1Var.b(false);
                kw1Var.rd();
            }
            vs1 vs1Var2 = kw1Var.E1;
            if (vs1Var2 != null && vs1Var2.a.getCurrentPosition() != 0) {
                kw1Var.E1.a.e(0, 0);
            }
        }
        vs1 vs1Var3 = kw1Var.E1;
        if (vs1Var3 != null) {
            vs1Var3.b(z);
        }
        dy6 mediaDataController = kw1Var.getMediaDataController();
        String str3 = kw1Var.I3;
        long j = kw1Var.l6;
        long j2 = kw1Var.d7;
        i = ((e) kw1Var).classGuid;
        mediaDataController.a2(str3, j, j2, i, 0, kw1Var.s4, false, kw1Var.D3, kw1Var.E3, true, kw1Var.F3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        kw1 kw1Var = this.b;
        nn0 nn0Var = kw1Var.Fd;
        if (kw1Var.J3 == null) {
            kw1Var.oc(false);
        }
        kw1Var.c6();
        if (kw1Var.C3) {
            kw1Var.X1.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, kw1Var.M6, true, true);
        } else if (kw1Var.D3 == null && kw1Var.E3 == null && kw1Var.i3 != null && TextUtils.equals(editTextBoldCursor.getText(), kh6.M0(2131745430, null))) {
            kw1Var.i3.callOnClick();
        }
        if (kw1Var.J3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != nn0Var.f) {
                if (z) {
                    kw1Var.d6();
                }
                nn0Var.a(z, true);
                ts1 ts1Var = kw1Var.F1;
                if (ts1Var != null) {
                    ts1Var.E(0);
                }
                if (z) {
                    kw1Var.oc(true);
                }
                kw1Var.Qc(false);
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
