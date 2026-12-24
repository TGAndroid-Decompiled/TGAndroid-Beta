package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qv1 extends p7 {
    public float a;
    public final zv1 b;

    public qv1(zv1 zv1Var) {
        this.b = zv1Var;
    }

    @Override
    public final boolean a() {
        if (this.b.K3 == null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        zv1 zv1Var;
        zv1 zv1Var2 = this.b;
        if (!zv1Var2.Ld.f) {
            if (zv1Var2.K3 != null && zv1Var2.F1 != null) {
                View currentView = zv1Var2.G1.getCurrentView();
                if (currentView instanceof iw1) {
                    zv1Var = ((iw1) currentView).a;
                } else {
                    zv1Var = zv1Var2;
                }
                if (!zv1Var.Jd.f) {
                    zv1Var.pc(true);
                    return false;
                }
                int currentPosition = zv1Var2.F1.a.getCurrentPosition();
                byte b = zv1Var2.H1;
                if (currentPosition != b) {
                    zv1Var2.F1.a.f(b, b);
                    return false;
                }
            } else if (zv1Var2.Jd.f) {
                zv1Var2.pc(false);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean d() {
        return this.b.D3;
    }

    @Override
    public final void f() {
        int i;
        zv1 zv1Var = this.b;
        zv1Var.b6();
        if (zv1Var.E3 == null && zv1Var.F3 == null) {
            if (zv1Var.D3) {
                zv1Var.Y1.getAdapter().U(null, 0, null, false, true);
                zv1Var.D3 = false;
                zv1Var.l0.P("", true);
            }
            t7 t7Var = zv1Var.l0;
            if (zv1Var.h8()) {
                i = 2131745458;
            } else {
                i = 2131745426;
            }
            t7Var.setSearchFieldHint(wi6.M0(i, null));
            zv1Var.i3.setVisibility(0);
            ImageView imageView = zv1Var.j3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            zv1Var.E3 = null;
            zv1Var.F3 = null;
            return;
        }
        ImageView imageView2 = zv1Var.j3;
        if (imageView2 != null) {
            imageView2.callOnClick();
        }
    }

    @Override
    public final void h() {
        int i;
        int i2;
        int i3;
        fc7 fc7Var;
        TLRPC.Chat chat;
        zv1 zv1Var = this.b;
        zv1Var.I3 = false;
        zv1Var.id();
        zv1Var.vd();
        ImageView imageView = zv1Var.i3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = zv1Var.j3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (zv1Var.D3) {
            zv1Var.Y1.getAdapter().U(null, 0, null, false, true);
            zv1Var.D3 = false;
        }
        zv1Var.Y1.setReversed(false);
        zv1Var.Y1.getAdapter().l0 = false;
        zv1Var.x5();
        zv1Var.E3 = null;
        zv1Var.F3 = null;
        zv1Var.K3 = null;
        t7 t7Var = zv1Var.l0;
        if (zv1Var.h8()) {
            i = 2131745458;
        } else {
            i = 2131745426;
        }
        t7Var.setSearchFieldHint(wi6.M0(i, null));
        zv1Var.l0.setSearchFieldCaption(null);
        zv1Var.Kd.a(false, true);
        zv1Var.Ld.a(false, true);
        if (zv1Var.b0.L0() && TextUtils.isEmpty(zv1Var.b0.getSlowModeTimer()) && (((chat = zv1Var.e) == null || bf2.q(chat)) && !zv1Var.e8())) {
            t7 t7Var2 = zv1Var.k0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = zv1Var.h0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            ht2 ht2Var = zv1Var.g0;
            if (ht2Var != null) {
                ht2Var.b(true);
            }
            t7 t7Var3 = zv1Var.q0;
            if (t7Var3 != null && zv1Var.oa) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = zv1Var.r0;
            if (r6Var2 != null && zv1Var.pa) {
                r6Var2.e(8);
            }
            t7 t7Var4 = zv1Var.m0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = zv1Var.n0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
        } else {
            t7 t7Var6 = zv1Var.k0;
            if (t7Var6 != null) {
                t7Var6.setVisibility(0);
            }
            r6 r6Var3 = zv1Var.r0;
            if (r6Var3 != null && zv1Var.pa) {
                r6Var3.e(0);
            }
            t7 t7Var7 = zv1Var.m0;
            if (t7Var7 != null) {
                t7Var7.setVisibility(0);
            }
            t7 t7Var8 = zv1Var.q0;
            if (t7Var8 != null && zv1Var.oa) {
                t7Var8.setVisibility(0);
            }
            r6 r6Var4 = zv1Var.h0;
            if (r6Var4 != null) {
                r6Var4.e(8);
            }
            ht2 ht2Var2 = zv1Var.g0;
            if (ht2Var2 != null) {
                ht2Var2.b(false);
            }
        }
        if (zv1Var.G1 != null) {
            if (zv1Var.F1.a.getCurrentPosition() != 0) {
                zv1Var.F1.a.f(0, 0);
                zv1Var.I1 = true;
            } else {
                zv1Var.G1.h.clear();
            }
        }
        int i4 = zv1Var.h4;
        if (i4 == 3 || i4 == 8 || ((zv1Var.t4 == 0 && !moc.B(zv1Var.f)) || ((fc7Var = zv1Var.n4) != null && fc7Var.Q1() < 10))) {
            zv1Var.l0.setVisibility(8);
        }
        zv1Var.s0 = false;
        zv1Var.Id();
        uz6 mediaDataController = zv1Var.getMediaDataController();
        mediaDataController.Z0.clear();
        mediaDataController.a1.clear();
        mediaDataController.b1.clear();
        if (zv1Var.e4 == 3) {
            i3 = ((e) zv1Var).currentAccount;
            am5.a(i3).b(3).a();
        } else {
            i2 = ((e) zv1Var).currentAccount;
            am5 a = am5.a(i2);
            a.b.a();
            a.c.a();
        }
        tk7 tk7Var = zv1Var.c4;
        if (tk7Var != null) {
            tk7Var.f();
        }
        zv1Var.cb();
        zv1Var.Sc(false);
        zv1Var.ld(0, true);
        zv1Var.Ld(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new pv1(this, (byte) 2));
        ofFloat.setInterpolator(a73.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        zv1Var.Jd.a(false, true);
        zv1Var.ud();
        zv1Var.G3 = null;
        zv1Var.vd();
        zv1Var.id();
        at1 at1Var = zv1Var.E1;
        if (at1Var != null) {
            at1Var.d.P(new d62((byte) 2));
            at1Var.h = 0L;
            zv1Var.E1.g(false);
        }
        ns1 ns1Var = zv1Var.F1;
        if (ns1Var != null) {
            ns1Var.b(false);
        }
        zv1Var.Kb(false);
    }

    @Override
    public final void i() {
        ns1 ns1Var;
        int i;
        zv1 zv1Var = this.b;
        boolean z = true;
        zv1Var.I3 = true;
        zv1Var.id();
        zv1Var.vd();
        if (((zv1Var.t4 != 0 && zv1Var.h4 != 3) || moc.B(zv1Var.f)) && !zv1Var.nd) {
            zv1Var.Aa(null);
        }
        if (zv1Var.l5) {
            zv1Var.saveKeyboardPositionBeforeTransition();
            if (!zv1Var.tb) {
                Activity parentActivity = zv1Var.getParentActivity();
                i = ((e) zv1Var).classGuid;
                bm.Z2(parentActivity, i);
            }
            bm.h3(new ep1(this, (byte) 12), 500L);
            in5 in5Var = zv1Var.w2;
            if (in5Var != null) {
                in5Var.f(true);
            }
            in5 in5Var2 = zv1Var.y2;
            if (in5Var2 != null) {
                in5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new pv1(this, (byte) 1));
        ofFloat.setInterpolator(a73.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        at1 at1Var = zv1Var.E1;
        if (at1Var != null) {
            if (zv1Var.tb || !at1Var.a() || zv1Var.K3 != null) {
                z = false;
            }
            at1Var.g(z);
        }
        if (zv1Var.K3 != null && (ns1Var = zv1Var.F1) != null) {
            int currentPosition = ns1Var.a.getCurrentPosition();
            byte b = zv1Var.H1;
            if (currentPosition != b) {
                zv1Var.F1.a.f(b, b);
            }
        }
    }

    @Override
    public final void j(ml4 ml4Var) {
        zv1 zv1Var = this.b;
        at1 at1Var = zv1Var.E1;
        if (at1Var != null) {
            at1Var.d.P(new d62((byte) 2));
            at1Var.h = 0L;
        }
        zv1Var.G3 = null;
        zv1Var.vd();
        zv1Var.id();
        zv1Var.Kb(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        k0c k0cVar;
        zv1 zv1Var = this.b;
        boolean z = false;
        zv1Var.sd(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = zv1Var.J3;
        }
        zv1Var.J3 = str;
        if (!TextUtils.isEmpty(str) && (zv1Var.J3.startsWith("$") || zv1Var.J3.startsWith("#"))) {
            zv1Var.c6();
            if (zv1Var.J3.contains("@")) {
                String str2 = zv1Var.J3;
                k0cVar = ((e) zv1Var).resourceProvider;
                zv1Var.presentFragment(new rl5(str2, k0cVar));
                return;
            }
            if (zv1Var.K3 == null) {
                zv1Var.K3 = zv1Var.J3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new pv1(this, (byte) 0));
                ofFloat.setInterpolator(a73.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                at1 at1Var = zv1Var.E1;
                if (at1Var != null) {
                    if (!zv1Var.tb && at1Var.a() && zv1Var.K3 == null) {
                        z = true;
                    }
                    at1Var.g(z);
                }
            }
            zv1Var.K3 = zv1Var.J3;
            zv1Var.c5(true);
            i2 = ((e) zv1Var).currentAccount;
            am5.a(i2).c(zv1Var.K3);
            zv1Var.J1.f.O(true);
            View currentView = zv1Var.G1.getCurrentView();
            if (zv1Var.e4 == 3) {
                i4 = ((e) zv1Var).currentAccount;
                am5.a(i4).b(3).a();
            } else {
                i3 = ((e) zv1Var).currentAccount;
                am5 a = am5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof iw1) {
                ((iw1) currentView).a.wd(zv1Var.K3);
            }
            zv1Var.ud();
            zv1Var.t2.e(true, true);
            zv1Var.pc(true);
            z = true;
        } else {
            zv1Var.K3 = null;
            ns1 ns1Var = zv1Var.F1;
            if (ns1Var != null) {
                ns1Var.b(false);
                zv1Var.ud();
            }
            ns1 ns1Var2 = zv1Var.F1;
            if (ns1Var2 != null && ns1Var2.a.getCurrentPosition() != 0) {
                zv1Var.F1.a.f(0, 0);
            }
        }
        ns1 ns1Var3 = zv1Var.F1;
        if (ns1Var3 != null) {
            ns1Var3.b(z);
        }
        uz6 mediaDataController = zv1Var.getMediaDataController();
        String str3 = zv1Var.J3;
        long j = zv1Var.m6;
        long j2 = zv1Var.e7;
        i = ((e) zv1Var).classGuid;
        mediaDataController.b2(str3, j, j2, i, 0, zv1Var.t4, false, zv1Var.E3, zv1Var.F3, true, zv1Var.G3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        zv1 zv1Var = this.b;
        mn0 mn0Var = zv1Var.Ld;
        if (zv1Var.K3 == null) {
            zv1Var.pc(false);
        }
        zv1Var.b6();
        if (zv1Var.D3) {
            zv1Var.Y1.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, zv1Var.N6, true, true);
        } else if (zv1Var.E3 == null && zv1Var.F3 == null && zv1Var.j3 != null && TextUtils.equals(editTextBoldCursor.getText(), wi6.M0(2131745356, null))) {
            zv1Var.j3.callOnClick();
        }
        if (zv1Var.K3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != mn0Var.f) {
                if (z) {
                    zv1Var.c6();
                }
                mn0Var.a(z, true);
                ks1 ks1Var = zv1Var.G1;
                if (ks1Var != null) {
                    ks1Var.E(0);
                }
                if (z) {
                    zv1Var.pc(true);
                }
                zv1Var.Sc(false);
            }
        }
    }

    @Override
    public final boolean m() {
        if (this.b.K3 == null) {
            return true;
        }
        return false;
    }
}
