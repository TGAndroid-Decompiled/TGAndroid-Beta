package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class fv1 extends n7 {
    public float a;
    public final ov1 b;

    public fv1(ov1 ov1Var) {
        this.b = ov1Var;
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
        ov1 ov1Var;
        ov1 ov1Var2 = this.b;
        if (!ov1Var2.Ad.f) {
            if (ov1Var2.J3 != null && ov1Var2.E1 != null) {
                View currentView = ov1Var2.F1.getCurrentView();
                if (currentView instanceof wv1) {
                    ov1Var = ((wv1) currentView).a;
                } else {
                    ov1Var = ov1Var2;
                }
                if (!ov1Var.yd.f) {
                    ov1Var.lc(true);
                    return false;
                }
                int currentPosition = ov1Var2.E1.a.getCurrentPosition();
                byte b = ov1Var2.G1;
                if (currentPosition != b) {
                    ov1Var2.E1.a.e(b, b);
                    return false;
                }
            } else if (ov1Var2.yd.f) {
                ov1Var2.lc(false);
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
        ov1 ov1Var = this.b;
        ov1Var.b6();
        if (ov1Var.D3 == null && ov1Var.E3 == null) {
            if (ov1Var.C3) {
                ov1Var.X1.getAdapter().U(null, 0, null, false, true);
                ov1Var.C3 = false;
                ov1Var.k0.P("", true);
            }
            r7 r7Var = ov1Var.k0;
            if (ov1Var.h8()) {
                i = 2131745588;
            } else {
                i = 2131745556;
            }
            r7Var.setSearchFieldHint(ue6.M0(i, null));
            ov1Var.h3.setVisibility(0);
            ImageView imageView = ov1Var.i3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ov1Var.D3 = null;
            ov1Var.E3 = null;
            return;
        }
        ImageView imageView2 = ov1Var.i3;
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
        TLRPC.Chat chat;
        ov1 ov1Var = this.b;
        ov1Var.H3 = false;
        ov1Var.bd();
        ov1Var.od();
        ImageView imageView = ov1Var.h3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = ov1Var.i3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (ov1Var.C3) {
            ov1Var.X1.getAdapter().U(null, 0, null, false, true);
            ov1Var.C3 = false;
        }
        ov1Var.X1.setReversed(false);
        ov1Var.X1.getAdapter().l0 = false;
        ov1Var.x5();
        ov1Var.D3 = null;
        ov1Var.E3 = null;
        ov1Var.J3 = null;
        r7 r7Var = ov1Var.k0;
        if (ov1Var.h8()) {
            i = 2131745588;
        } else {
            i = 2131745556;
        }
        r7Var.setSearchFieldHint(ue6.M0(i, null));
        ov1Var.k0.setSearchFieldCaption(null);
        ov1Var.zd.a(false, true);
        ov1Var.Ad.a(false, true);
        if (ov1Var.a0.L0() && TextUtils.isEmpty(ov1Var.a0.getSlowModeTimer()) && (((chat = ov1Var.e) == null || ae2.q(chat)) && !ov1Var.e8())) {
            r7 r7Var2 = ov1Var.j0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            q6 q6Var = ov1Var.g0;
            if (q6Var != null) {
                q6Var.e(0);
            }
            bs2 bs2Var = ov1Var.f0;
            if (bs2Var != null) {
                bs2Var.b(true);
            }
            r7 r7Var3 = ov1Var.p0;
            if (r7Var3 != null && ov1Var.ja) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = ov1Var.q0;
            if (q6Var2 != null && ov1Var.ka) {
                q6Var2.e(8);
            }
            r7 r7Var4 = ov1Var.l0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = ov1Var.m0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
        } else {
            r7 r7Var6 = ov1Var.j0;
            if (r7Var6 != null) {
                r7Var6.setVisibility(0);
            }
            q6 q6Var3 = ov1Var.q0;
            if (q6Var3 != null && ov1Var.ka) {
                q6Var3.e(0);
            }
            r7 r7Var7 = ov1Var.l0;
            if (r7Var7 != null) {
                r7Var7.setVisibility(0);
            }
            r7 r7Var8 = ov1Var.p0;
            if (r7Var8 != null && ov1Var.ja) {
                r7Var8.setVisibility(0);
            }
            q6 q6Var4 = ov1Var.g0;
            if (q6Var4 != null) {
                q6Var4.e(8);
            }
            bs2 bs2Var2 = ov1Var.f0;
            if (bs2Var2 != null) {
                bs2Var2.b(false);
            }
        }
        if (ov1Var.F1 != null) {
            if (ov1Var.E1.a.getCurrentPosition() != 0) {
                ov1Var.E1.a.e(0, 0);
                ov1Var.H1 = true;
            } else {
                ov1Var.F1.h.clear();
            }
        }
        int i4 = ov1Var.g4;
        if (i4 == 3 || i4 == 8 || ((ov1Var.s4 == 0 && !lgc.B(ov1Var.f)) || ((z77Var = ov1Var.m4) != null && z77Var.M1() < 10))) {
            ov1Var.k0.setVisibility(8);
        }
        ov1Var.r0 = false;
        ov1Var.Bd();
        nv6 mediaDataController = ov1Var.getMediaDataController();
        mediaDataController.Z0.clear();
        mediaDataController.a1.clear();
        mediaDataController.b1.clear();
        if (ov1Var.d4 == 3) {
            i3 = ((e) ov1Var).currentAccount;
            ci5.a(i3).b(3).a();
        } else {
            i2 = ((e) ov1Var).currentAccount;
            ci5 a = ci5.a(i2);
            a.b.a();
            a.c.a();
        }
        jg7 jg7Var = ov1Var.b4;
        if (jg7Var != null) {
            jg7Var.f();
        }
        ov1Var.cb();
        ov1Var.Nc(false);
        ov1Var.ed(0, true);
        ov1Var.Ed(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new ev1(this, (byte) 2));
        ofFloat.setInterpolator(q53.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ov1Var.yd.a(false, true);
        ov1Var.nd();
        ov1Var.F3 = null;
        ov1Var.od();
        ov1Var.bd();
        ms1 ms1Var = ov1Var.D1;
        if (ms1Var != null) {
            ms1Var.d.N(new q52((byte) 2));
            ms1Var.h = 0L;
            ov1Var.D1.g(false);
        }
        xr1 xr1Var = ov1Var.E1;
        if (xr1Var != null) {
            xr1Var.b(false);
        }
        ov1Var.Ib(false);
    }

    @Override
    public final void i() {
        xr1 xr1Var;
        int i;
        ov1 ov1Var = this.b;
        boolean z = true;
        ov1Var.H3 = true;
        ov1Var.bd();
        ov1Var.od();
        if (((ov1Var.s4 != 0 && ov1Var.g4 != 3) || lgc.B(ov1Var.f)) && !ov1Var.cd) {
            ov1Var.Aa(null);
        }
        if (ov1Var.k5) {
            ov1Var.saveKeyboardPositionBeforeTransition();
            if (!ov1Var.ob) {
                Activity parentActivity = ov1Var.getParentActivity();
                i = ((e) ov1Var).classGuid;
                gl.W2(parentActivity, i);
            }
            gl.e3(new no1(this, (byte) 12), 500L);
            kj5 kj5Var = ov1Var.v2;
            if (kj5Var != null) {
                kj5Var.f(true);
            }
            kj5 kj5Var2 = ov1Var.x2;
            if (kj5Var2 != null) {
                kj5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new ev1(this, (byte) 1));
        ofFloat.setInterpolator(q53.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ms1 ms1Var = ov1Var.D1;
        if (ms1Var != null) {
            if (ov1Var.ob || !ms1Var.a() || ov1Var.J3 != null) {
                z = false;
            }
            ms1Var.g(z);
        }
        if (ov1Var.J3 != null && (xr1Var = ov1Var.E1) != null) {
            int currentPosition = xr1Var.a.getCurrentPosition();
            byte b = ov1Var.G1;
            if (currentPosition != b) {
                ov1Var.E1.a.e(b, b);
            }
        }
    }

    @Override
    public final void j(qj4 qj4Var) {
        ov1 ov1Var = this.b;
        ms1 ms1Var = ov1Var.D1;
        if (ms1Var != null) {
            ms1Var.d.N(new q52((byte) 2));
            ms1Var.h = 0L;
        }
        ov1Var.F3 = null;
        ov1Var.od();
        ov1Var.bd();
        ov1Var.Ib(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        vsb vsbVar;
        ov1 ov1Var = this.b;
        boolean z = false;
        ov1Var.ld(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = ov1Var.I3;
        }
        ov1Var.I3 = str;
        if (!TextUtils.isEmpty(str) && (ov1Var.I3.startsWith("$") || ov1Var.I3.startsWith("#"))) {
            ov1Var.c6();
            if (ov1Var.I3.contains("@")) {
                String str2 = ov1Var.I3;
                vsbVar = ((e) ov1Var).resourceProvider;
                ov1Var.presentFragment(new th5(str2, vsbVar));
                return;
            }
            if (ov1Var.J3 == null) {
                ov1Var.J3 = ov1Var.I3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new ev1(this, (byte) 0));
                ofFloat.setInterpolator(q53.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                ms1 ms1Var = ov1Var.D1;
                if (ms1Var != null) {
                    if (!ov1Var.ob && ms1Var.a() && ov1Var.J3 == null) {
                        z = true;
                    }
                    ms1Var.g(z);
                }
            }
            ov1Var.J3 = ov1Var.I3;
            ov1Var.c5(true);
            i2 = ((e) ov1Var).currentAccount;
            ci5.a(i2).c(ov1Var.J3);
            ov1Var.I1.f.O(true);
            View currentView = ov1Var.F1.getCurrentView();
            if (ov1Var.d4 == 3) {
                i4 = ((e) ov1Var).currentAccount;
                ci5.a(i4).b(3).a();
            } else {
                i3 = ((e) ov1Var).currentAccount;
                ci5 a = ci5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof wv1) {
                ((wv1) currentView).a.pd(ov1Var.J3);
            }
            ov1Var.nd();
            ov1Var.s2.e(true, true);
            ov1Var.lc(true);
            z = true;
        } else {
            ov1Var.J3 = null;
            xr1 xr1Var = ov1Var.E1;
            if (xr1Var != null) {
                xr1Var.b(false);
                ov1Var.nd();
            }
            xr1 xr1Var2 = ov1Var.E1;
            if (xr1Var2 != null && xr1Var2.a.getCurrentPosition() != 0) {
                ov1Var.E1.a.e(0, 0);
            }
        }
        xr1 xr1Var3 = ov1Var.E1;
        if (xr1Var3 != null) {
            xr1Var3.b(z);
        }
        nv6 mediaDataController = ov1Var.getMediaDataController();
        String str3 = ov1Var.I3;
        long j = ov1Var.l6;
        long j2 = ov1Var.d7;
        i = ((e) ov1Var).classGuid;
        mediaDataController.a2(str3, j, j2, i, 0, ov1Var.s4, false, ov1Var.D3, ov1Var.E3, true, ov1Var.F3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        ov1 ov1Var = this.b;
        qm0 qm0Var = ov1Var.Ad;
        if (ov1Var.J3 == null) {
            ov1Var.lc(false);
        }
        ov1Var.b6();
        if (ov1Var.C3) {
            ov1Var.X1.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, ov1Var.M6, true, true);
        } else if (ov1Var.D3 == null && ov1Var.E3 == null && ov1Var.i3 != null && TextUtils.equals(editTextBoldCursor.getText(), ue6.M0(2131745486, null))) {
            ov1Var.i3.callOnClick();
        }
        if (ov1Var.J3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != qm0Var.f) {
                if (z) {
                    ov1Var.c6();
                }
                qm0Var.a(z, true);
                vr1 vr1Var = ov1Var.F1;
                if (vr1Var != null) {
                    vr1Var.E(0);
                }
                if (z) {
                    ov1Var.lc(true);
                }
                ov1Var.Nc(false);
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
