package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class tv1 extends n7 {
    public float a;
    public final cw1 b;

    public tv1(cw1 cw1Var) {
        this.b = cw1Var;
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
        cw1 cw1Var;
        cw1 cw1Var2 = this.b;
        if (!cw1Var2.Ad.f) {
            if (cw1Var2.J3 != null && cw1Var2.E1 != null) {
                View currentView = cw1Var2.F1.getCurrentView();
                if (currentView instanceof kw1) {
                    cw1Var = ((kw1) currentView).a;
                } else {
                    cw1Var = cw1Var2;
                }
                if (!cw1Var.yd.f) {
                    cw1Var.mc(true);
                    return false;
                }
                int currentPosition = cw1Var2.E1.a.getCurrentPosition();
                byte b = cw1Var2.G1;
                if (currentPosition != b) {
                    cw1Var2.E1.a.e(b, b);
                    return false;
                }
            } else if (cw1Var2.yd.f) {
                cw1Var2.mc(false);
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
        cw1 cw1Var = this.b;
        cw1Var.c6();
        if (cw1Var.D3 == null && cw1Var.E3 == null) {
            if (cw1Var.C3) {
                cw1Var.X1.getAdapter().U(null, 0, null, false, true);
                cw1Var.C3 = false;
                cw1Var.k0.P("", true);
            }
            r7 r7Var = cw1Var.k0;
            if (cw1Var.i8()) {
                i = 2131745581;
            } else {
                i = 2131745549;
            }
            r7Var.setSearchFieldHint(qf6.M0(i, null));
            cw1Var.h3.setVisibility(0);
            ImageView imageView = cw1Var.i3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            cw1Var.D3 = null;
            cw1Var.E3 = null;
            return;
        }
        ImageView imageView2 = cw1Var.i3;
        if (imageView2 != null) {
            imageView2.callOnClick();
        }
    }

    @Override
    public final void h() {
        int i;
        int i2;
        int i3;
        u87 u87Var;
        TLRPC.Chat chat;
        cw1 cw1Var = this.b;
        cw1Var.H3 = false;
        cw1Var.dd();
        cw1Var.qd();
        ImageView imageView = cw1Var.h3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = cw1Var.i3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (cw1Var.C3) {
            cw1Var.X1.getAdapter().U(null, 0, null, false, true);
            cw1Var.C3 = false;
        }
        cw1Var.X1.setReversed(false);
        cw1Var.X1.getAdapter().l0 = false;
        cw1Var.y5();
        cw1Var.D3 = null;
        cw1Var.E3 = null;
        cw1Var.J3 = null;
        r7 r7Var = cw1Var.k0;
        if (cw1Var.i8()) {
            i = 2131745581;
        } else {
            i = 2131745549;
        }
        r7Var.setSearchFieldHint(qf6.M0(i, null));
        cw1Var.k0.setSearchFieldCaption(null);
        cw1Var.zd.a(false, true);
        cw1Var.Ad.a(false, true);
        if (cw1Var.a0.K0() && TextUtils.isEmpty(cw1Var.a0.getSlowModeTimer()) && (((chat = cw1Var.e) == null || oe2.q(chat)) && !cw1Var.f8())) {
            r7 r7Var2 = cw1Var.j0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            q6 q6Var = cw1Var.g0;
            if (q6Var != null) {
                q6Var.e(0);
            }
            ps2 ps2Var = cw1Var.f0;
            if (ps2Var != null) {
                ps2Var.b(true);
            }
            r7 r7Var3 = cw1Var.p0;
            if (r7Var3 != null && cw1Var.ja) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = cw1Var.q0;
            if (q6Var2 != null && cw1Var.ka) {
                q6Var2.e(8);
            }
            r7 r7Var4 = cw1Var.l0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = cw1Var.m0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
        } else {
            r7 r7Var6 = cw1Var.j0;
            if (r7Var6 != null) {
                r7Var6.setVisibility(0);
            }
            q6 q6Var3 = cw1Var.q0;
            if (q6Var3 != null && cw1Var.ka) {
                q6Var3.e(0);
            }
            r7 r7Var7 = cw1Var.l0;
            if (r7Var7 != null) {
                r7Var7.setVisibility(0);
            }
            r7 r7Var8 = cw1Var.p0;
            if (r7Var8 != null && cw1Var.ja) {
                r7Var8.setVisibility(0);
            }
            q6 q6Var4 = cw1Var.g0;
            if (q6Var4 != null) {
                q6Var4.e(8);
            }
            ps2 ps2Var2 = cw1Var.f0;
            if (ps2Var2 != null) {
                ps2Var2.b(false);
            }
        }
        if (cw1Var.F1 != null) {
            if (cw1Var.E1.a.getCurrentPosition() != 0) {
                cw1Var.E1.a.e(0, 0);
                cw1Var.H1 = true;
            } else {
                cw1Var.F1.h.clear();
            }
        }
        int i4 = cw1Var.g4;
        if (i4 == 3 || i4 == 8 || ((cw1Var.s4 == 0 && !mhc.B(cw1Var.f)) || ((u87Var = cw1Var.m4) != null && u87Var.N1() < 10))) {
            cw1Var.k0.setVisibility(8);
        }
        cw1Var.r0 = false;
        cw1Var.Dd();
        iw6 mediaDataController = cw1Var.getMediaDataController();
        mediaDataController.Z0.clear();
        mediaDataController.a1.clear();
        mediaDataController.b1.clear();
        if (cw1Var.d4 == 3) {
            i3 = ((e) cw1Var).currentAccount;
            yi5.a(i3).b(3).a();
        } else {
            i2 = ((e) cw1Var).currentAccount;
            yi5 a = yi5.a(i2);
            a.b.a();
            a.c.a();
        }
        eh7 eh7Var = cw1Var.b4;
        if (eh7Var != null) {
            eh7Var.f();
        }
        cw1Var.db();
        cw1Var.Oc(false);
        cw1Var.gd(0, true);
        cw1Var.Gd(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new sv1(this, (byte) 2));
        ofFloat.setInterpolator(k63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        cw1Var.yd.a(false, true);
        cw1Var.pd();
        cw1Var.F3 = null;
        cw1Var.qd();
        cw1Var.dd();
        at1 at1Var = cw1Var.D1;
        if (at1Var != null) {
            at1Var.d.N(new e62((byte) 2));
            at1Var.h = 0L;
            cw1Var.D1.g(false);
        }
        ls1 ls1Var = cw1Var.E1;
        if (ls1Var != null) {
            ls1Var.b(false);
        }
        cw1Var.Jb(false);
    }

    @Override
    public final void i() {
        ls1 ls1Var;
        int i;
        cw1 cw1Var = this.b;
        boolean z = true;
        cw1Var.H3 = true;
        cw1Var.dd();
        cw1Var.qd();
        if (((cw1Var.s4 != 0 && cw1Var.g4 != 3) || mhc.B(cw1Var.f)) && !cw1Var.cd) {
            cw1Var.Ba(null);
        }
        if (cw1Var.k5) {
            cw1Var.saveKeyboardPositionBeforeTransition();
            if (!cw1Var.ob) {
                Activity parentActivity = cw1Var.getParentActivity();
                i = ((e) cw1Var).classGuid;
                pl.X2(parentActivity, i);
            }
            pl.f3(new cp1(this, (byte) 12), 500L);
            gk5 gk5Var = cw1Var.v2;
            if (gk5Var != null) {
                gk5Var.f(true);
            }
            gk5 gk5Var2 = cw1Var.x2;
            if (gk5Var2 != null) {
                gk5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new sv1(this, (byte) 1));
        ofFloat.setInterpolator(k63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        at1 at1Var = cw1Var.D1;
        if (at1Var != null) {
            if (cw1Var.ob || !at1Var.a() || cw1Var.J3 != null) {
                z = false;
            }
            at1Var.g(z);
        }
        if (cw1Var.J3 != null && (ls1Var = cw1Var.E1) != null) {
            int currentPosition = ls1Var.a.getCurrentPosition();
            byte b = cw1Var.G1;
            if (currentPosition != b) {
                cw1Var.E1.a.e(b, b);
            }
        }
    }

    @Override
    public final void j(kk4 kk4Var) {
        cw1 cw1Var = this.b;
        at1 at1Var = cw1Var.D1;
        if (at1Var != null) {
            at1Var.d.N(new e62((byte) 2));
            at1Var.h = 0L;
        }
        cw1Var.F3 = null;
        cw1Var.qd();
        cw1Var.dd();
        cw1Var.Jb(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        stb stbVar;
        cw1 cw1Var = this.b;
        boolean z = false;
        cw1Var.nd(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = cw1Var.I3;
        }
        cw1Var.I3 = str;
        if (!TextUtils.isEmpty(str) && (cw1Var.I3.startsWith("$") || cw1Var.I3.startsWith("#"))) {
            cw1Var.d6();
            if (cw1Var.I3.contains("@")) {
                String str2 = cw1Var.I3;
                stbVar = ((e) cw1Var).resourceProvider;
                cw1Var.presentFragment(new pi5(str2, stbVar));
                return;
            }
            if (cw1Var.J3 == null) {
                cw1Var.J3 = cw1Var.I3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new sv1(this, (byte) 0));
                ofFloat.setInterpolator(k63.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                at1 at1Var = cw1Var.D1;
                if (at1Var != null) {
                    if (!cw1Var.ob && at1Var.a() && cw1Var.J3 == null) {
                        z = true;
                    }
                    at1Var.g(z);
                }
            }
            cw1Var.J3 = cw1Var.I3;
            cw1Var.d5(true);
            i2 = ((e) cw1Var).currentAccount;
            yi5.a(i2).c(cw1Var.J3);
            cw1Var.I1.f.O(true);
            View currentView = cw1Var.F1.getCurrentView();
            if (cw1Var.d4 == 3) {
                i4 = ((e) cw1Var).currentAccount;
                yi5.a(i4).b(3).a();
            } else {
                i3 = ((e) cw1Var).currentAccount;
                yi5 a = yi5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof kw1) {
                ((kw1) currentView).a.rd(cw1Var.J3);
            }
            cw1Var.pd();
            cw1Var.s2.e(true, true);
            cw1Var.mc(true);
            z = true;
        } else {
            cw1Var.J3 = null;
            ls1 ls1Var = cw1Var.E1;
            if (ls1Var != null) {
                ls1Var.b(false);
                cw1Var.pd();
            }
            ls1 ls1Var2 = cw1Var.E1;
            if (ls1Var2 != null && ls1Var2.a.getCurrentPosition() != 0) {
                cw1Var.E1.a.e(0, 0);
            }
        }
        ls1 ls1Var3 = cw1Var.E1;
        if (ls1Var3 != null) {
            ls1Var3.b(z);
        }
        iw6 mediaDataController = cw1Var.getMediaDataController();
        String str3 = cw1Var.I3;
        long j = cw1Var.l6;
        long j2 = cw1Var.d7;
        i = ((e) cw1Var).classGuid;
        mediaDataController.a2(str3, j, j2, i, 0, cw1Var.s4, false, cw1Var.D3, cw1Var.E3, true, cw1Var.F3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        cw1 cw1Var = this.b;
        dn0 dn0Var = cw1Var.Ad;
        if (cw1Var.J3 == null) {
            cw1Var.mc(false);
        }
        cw1Var.c6();
        if (cw1Var.C3) {
            cw1Var.X1.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, cw1Var.M6, true, true);
        } else if (cw1Var.D3 == null && cw1Var.E3 == null && cw1Var.i3 != null && TextUtils.equals(editTextBoldCursor.getText(), qf6.M0(2131745479, null))) {
            cw1Var.i3.callOnClick();
        }
        if (cw1Var.J3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != dn0Var.f) {
                if (z) {
                    cw1Var.d6();
                }
                dn0Var.a(z, true);
                js1 js1Var = cw1Var.F1;
                if (js1Var != null) {
                    js1Var.D(0);
                }
                if (z) {
                    cw1Var.mc(true);
                }
                cw1Var.Oc(false);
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
