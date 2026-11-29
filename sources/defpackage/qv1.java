package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qv1 extends n7 {
    public float a;
    public final zv1 b;

    public qv1(zv1 zv1Var) {
        this.b = zv1Var;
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
        zv1 zv1Var;
        zv1 zv1Var2 = this.b;
        if (!zv1Var2.zd.f) {
            if (zv1Var2.J3 != null && zv1Var2.E1 != null) {
                View currentView = zv1Var2.F1.getCurrentView();
                if (currentView instanceof hw1) {
                    zv1Var = ((hw1) currentView).a;
                } else {
                    zv1Var = zv1Var2;
                }
                if (!zv1Var.xd.f) {
                    zv1Var.oc(true);
                    return false;
                }
                int currentPosition = zv1Var2.E1.a.getCurrentPosition();
                byte b = zv1Var2.G1;
                if (currentPosition != b) {
                    zv1Var2.E1.a.e(b, b);
                    return false;
                }
            } else if (zv1Var2.xd.f) {
                zv1Var2.oc(false);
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
        zv1 zv1Var = this.b;
        zv1Var.c6();
        if (zv1Var.D3 == null && zv1Var.E3 == null) {
            if (zv1Var.C3) {
                zv1Var.X1.getAdapter().U(null, 0, null, false, true);
                zv1Var.C3 = false;
                zv1Var.k0.P("", true);
            }
            r7 r7Var = zv1Var.k0;
            if (zv1Var.j8()) {
                i = 2131745564;
            } else {
                i = 2131745532;
            }
            r7Var.setSearchFieldHint(nd6.M0(i, null));
            zv1Var.h3.setVisibility(0);
            ImageView imageView = zv1Var.i3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            zv1Var.D3 = null;
            zv1Var.E3 = null;
            return;
        }
        ImageView imageView2 = zv1Var.i3;
        if (imageView2 != null) {
            imageView2.callOnClick();
        }
    }

    @Override
    public final void h() {
        int i;
        int i2;
        int i3;
        s67 s67Var;
        TLRPC.Chat chat;
        zv1 zv1Var = this.b;
        zv1Var.H3 = false;
        zv1Var.ed();
        zv1Var.rd();
        ImageView imageView = zv1Var.h3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = zv1Var.i3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (zv1Var.C3) {
            zv1Var.X1.getAdapter().U(null, 0, null, false, true);
            zv1Var.C3 = false;
        }
        zv1Var.X1.setReversed(false);
        zv1Var.X1.getAdapter().l0 = false;
        zv1Var.y5();
        zv1Var.D3 = null;
        zv1Var.E3 = null;
        zv1Var.J3 = null;
        r7 r7Var = zv1Var.k0;
        if (zv1Var.j8()) {
            i = 2131745564;
        } else {
            i = 2131745532;
        }
        r7Var.setSearchFieldHint(nd6.M0(i, null));
        zv1Var.k0.setSearchFieldCaption(null);
        zv1Var.yd.a(false, true);
        zv1Var.zd.a(false, true);
        if (zv1Var.a0.L0() && TextUtils.isEmpty(zv1Var.a0.getSlowModeTimer()) && (((chat = zv1Var.e) == null || de2.q(chat)) && !zv1Var.g8())) {
            r7 r7Var2 = zv1Var.j0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            q6 q6Var = zv1Var.g0;
            if (q6Var != null) {
                q6Var.e(0);
            }
            es2 es2Var = zv1Var.f0;
            if (es2Var != null) {
                es2Var.b(true);
            }
            r7 r7Var3 = zv1Var.p0;
            if (r7Var3 != null && zv1Var.ia) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = zv1Var.q0;
            if (q6Var2 != null && zv1Var.ja) {
                q6Var2.e(8);
            }
            r7 r7Var4 = zv1Var.l0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = zv1Var.m0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
        } else {
            r7 r7Var6 = zv1Var.j0;
            if (r7Var6 != null) {
                r7Var6.setVisibility(0);
            }
            q6 q6Var3 = zv1Var.q0;
            if (q6Var3 != null && zv1Var.ja) {
                q6Var3.e(0);
            }
            r7 r7Var7 = zv1Var.l0;
            if (r7Var7 != null) {
                r7Var7.setVisibility(0);
            }
            r7 r7Var8 = zv1Var.p0;
            if (r7Var8 != null && zv1Var.ia) {
                r7Var8.setVisibility(0);
            }
            q6 q6Var4 = zv1Var.g0;
            if (q6Var4 != null) {
                q6Var4.e(8);
            }
            es2 es2Var2 = zv1Var.f0;
            if (es2Var2 != null) {
                es2Var2.b(false);
            }
        }
        if (zv1Var.F1 != null) {
            if (zv1Var.E1.a.getCurrentPosition() != 0) {
                zv1Var.E1.a.e(0, 0);
                zv1Var.H1 = true;
            } else {
                zv1Var.F1.h.clear();
            }
        }
        int i4 = zv1Var.g4;
        if (i4 == 3 || i4 == 8 || ((zv1Var.s4 == 0 && !nec.B(zv1Var.f)) || ((s67Var = zv1Var.m4) != null && s67Var.M1() < 10))) {
            zv1Var.k0.setVisibility(8);
        }
        zv1Var.r0 = false;
        zv1Var.Ed();
        iu6 mediaDataController = zv1Var.getMediaDataController();
        mediaDataController.Z0.clear();
        mediaDataController.a1.clear();
        mediaDataController.b1.clear();
        if (zv1Var.d4 == 3) {
            i3 = ((e) zv1Var).currentAccount;
            wg5.a(i3).b(3).a();
        } else {
            i2 = ((e) zv1Var).currentAccount;
            wg5 a = wg5.a(i2);
            a.b.a();
            a.c.a();
        }
        cf7 cf7Var = zv1Var.b4;
        if (cf7Var != null) {
            cf7Var.f();
        }
        zv1Var.db();
        zv1Var.Qc(false);
        zv1Var.hd(0, true);
        zv1Var.Hd(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new pv1(this, (byte) 2));
        ofFloat.setInterpolator(r53.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        zv1Var.xd.a(false, true);
        zv1Var.qd();
        zv1Var.F3 = null;
        zv1Var.rd();
        zv1Var.ed();
        zs1 zs1Var = zv1Var.D1;
        if (zs1Var != null) {
            zs1Var.d.N(new u52((byte) 2));
            zs1Var.h = 0L;
            zv1Var.D1.g(false);
        }
        ks1 ks1Var = zv1Var.E1;
        if (ks1Var != null) {
            ks1Var.b(false);
        }
        zv1Var.Jb(false);
    }

    @Override
    public final void i() {
        ks1 ks1Var;
        int i;
        zv1 zv1Var = this.b;
        boolean z = true;
        zv1Var.H3 = true;
        zv1Var.ed();
        zv1Var.rd();
        if (((zv1Var.s4 != 0 && zv1Var.g4 != 3) || nec.B(zv1Var.f)) && !zv1Var.bd) {
            zv1Var.Ca(null);
        }
        if (zv1Var.k5) {
            zv1Var.saveKeyboardPositionBeforeTransition();
            if (!zv1Var.nb) {
                Activity parentActivity = zv1Var.getParentActivity();
                i = ((e) zv1Var).classGuid;
                hm.V2(parentActivity, i);
            }
            hm.d3(new zo1(this, (byte) 12), 500L);
            ei5 ei5Var = zv1Var.v2;
            if (ei5Var != null) {
                ei5Var.f(true);
            }
            ei5 ei5Var2 = zv1Var.x2;
            if (ei5Var2 != null) {
                ei5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new pv1(this, (byte) 1));
        ofFloat.setInterpolator(r53.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        zs1 zs1Var = zv1Var.D1;
        if (zs1Var != null) {
            if (zv1Var.nb || !zs1Var.a() || zv1Var.J3 != null) {
                z = false;
            }
            zs1Var.g(z);
        }
        if (zv1Var.J3 != null && (ks1Var = zv1Var.E1) != null) {
            int currentPosition = ks1Var.a.getCurrentPosition();
            byte b = zv1Var.G1;
            if (currentPosition != b) {
                zv1Var.E1.a.e(b, b);
            }
        }
    }

    @Override
    public final void j(vi4 vi4Var) {
        zv1 zv1Var = this.b;
        zs1 zs1Var = zv1Var.D1;
        if (zs1Var != null) {
            zs1Var.d.N(new u52((byte) 2));
            zs1Var.h = 0L;
        }
        zv1Var.F3 = null;
        zv1Var.rd();
        zv1Var.ed();
        zv1Var.Jb(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        wqb wqbVar;
        zv1 zv1Var = this.b;
        boolean z = false;
        zv1Var.od(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = zv1Var.I3;
        }
        zv1Var.I3 = str;
        if (!TextUtils.isEmpty(str) && (zv1Var.I3.startsWith("$") || zv1Var.I3.startsWith("#"))) {
            zv1Var.d6();
            if (zv1Var.I3.contains("@")) {
                String str2 = zv1Var.I3;
                wqbVar = ((e) zv1Var).resourceProvider;
                zv1Var.presentFragment(new ng5(str2, wqbVar));
                return;
            }
            if (zv1Var.J3 == null) {
                zv1Var.J3 = zv1Var.I3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new pv1(this, (byte) 0));
                ofFloat.setInterpolator(r53.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                zs1 zs1Var = zv1Var.D1;
                if (zs1Var != null) {
                    if (!zv1Var.nb && zs1Var.a() && zv1Var.J3 == null) {
                        z = true;
                    }
                    zs1Var.g(z);
                }
            }
            zv1Var.J3 = zv1Var.I3;
            zv1Var.d5(true);
            i2 = ((e) zv1Var).currentAccount;
            wg5.a(i2).c(zv1Var.J3);
            zv1Var.I1.f.O(true);
            View currentView = zv1Var.F1.getCurrentView();
            if (zv1Var.d4 == 3) {
                i4 = ((e) zv1Var).currentAccount;
                wg5.a(i4).b(3).a();
            } else {
                i3 = ((e) zv1Var).currentAccount;
                wg5 a = wg5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof hw1) {
                ((hw1) currentView).a.sd(zv1Var.J3);
            }
            zv1Var.qd();
            zv1Var.s2.e(true, true);
            zv1Var.oc(true);
            z = true;
        } else {
            zv1Var.J3 = null;
            ks1 ks1Var = zv1Var.E1;
            if (ks1Var != null) {
                ks1Var.b(false);
                zv1Var.qd();
            }
            ks1 ks1Var2 = zv1Var.E1;
            if (ks1Var2 != null && ks1Var2.a.getCurrentPosition() != 0) {
                zv1Var.E1.a.e(0, 0);
            }
        }
        ks1 ks1Var3 = zv1Var.E1;
        if (ks1Var3 != null) {
            ks1Var3.b(z);
        }
        iu6 mediaDataController = zv1Var.getMediaDataController();
        String str3 = zv1Var.I3;
        long j = zv1Var.l6;
        long j2 = zv1Var.d7;
        i = ((e) zv1Var).classGuid;
        mediaDataController.a2(str3, j, j2, i, 0, zv1Var.s4, false, zv1Var.D3, zv1Var.E3, true, zv1Var.F3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        zv1 zv1Var = this.b;
        fn0 fn0Var = zv1Var.zd;
        if (zv1Var.J3 == null) {
            zv1Var.oc(false);
        }
        zv1Var.c6();
        if (zv1Var.C3) {
            zv1Var.X1.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, zv1Var.M6, true, true);
        } else if (zv1Var.D3 == null && zv1Var.E3 == null && zv1Var.i3 != null && TextUtils.equals(editTextBoldCursor.getText(), nd6.M0(2131745462, null))) {
            zv1Var.i3.callOnClick();
        }
        if (zv1Var.J3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != fn0Var.f) {
                if (z) {
                    zv1Var.d6();
                }
                fn0Var.a(z, true);
                is1 is1Var = zv1Var.F1;
                if (is1Var != null) {
                    is1Var.F(0);
                }
                if (z) {
                    zv1Var.oc(true);
                }
                zv1Var.Qc(false);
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
