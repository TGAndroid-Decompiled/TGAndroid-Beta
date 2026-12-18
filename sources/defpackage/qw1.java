package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qw1 extends p7 {
    public float a;
    public final zw1 b;

    public qw1(zw1 zw1Var) {
        this.b = zw1Var;
    }

    @Override
    public final boolean a() {
        if (this.b.M3 == null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        zw1 zw1Var;
        zw1 zw1Var2 = this.b;
        if (!zw1Var2.Md.f) {
            if (zw1Var2.M3 != null && zw1Var2.H1 != null) {
                View currentView = zw1Var2.I1.getCurrentView();
                if (currentView instanceof ix1) {
                    zw1Var = ((ix1) currentView).a;
                } else {
                    zw1Var = zw1Var2;
                }
                if (!zw1Var.Kd.f) {
                    zw1Var.tc(true);
                    return false;
                }
                int currentPosition = zw1Var2.H1.a.getCurrentPosition();
                byte b = zw1Var2.J1;
                if (currentPosition != b) {
                    zw1Var2.H1.a.f(b, b);
                    return false;
                }
            } else if (zw1Var2.Kd.f) {
                zw1Var2.tc(false);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean d() {
        return this.b.F3;
    }

    @Override
    public final void f() {
        int i;
        zw1 zw1Var = this.b;
        zw1Var.i6();
        if (zw1Var.G3 == null && zw1Var.H3 == null) {
            if (zw1Var.F3) {
                zw1Var.a2.getAdapter().U(null, 0, null, false, true);
                zw1Var.F3 = false;
                zw1Var.n0.P("", true);
            }
            t7 t7Var = zw1Var.n0;
            if (zw1Var.m8()) {
                i = 2131745472;
            } else {
                i = 2131745440;
            }
            t7Var.setSearchFieldHint(on6.M0(i, null));
            zw1Var.k3.setVisibility(0);
            ImageView imageView = zw1Var.l3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            zw1Var.G3 = null;
            zw1Var.H3 = null;
            return;
        }
        ImageView imageView2 = zw1Var.l3;
        if (imageView2 != null) {
            imageView2.callOnClick();
        }
    }

    @Override
    public final void h() {
        int i;
        int i2;
        int i3;
        ug7 ug7Var;
        TLRPC.Chat chat;
        zw1 zw1Var = this.b;
        zw1Var.K3 = false;
        zw1Var.ld();
        zw1Var.yd();
        ImageView imageView = zw1Var.k3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = zw1Var.l3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (zw1Var.F3) {
            zw1Var.a2.getAdapter().U(null, 0, null, false, true);
            zw1Var.F3 = false;
        }
        zw1Var.a2.setReversed(false);
        zw1Var.a2.getAdapter().o0 = false;
        zw1Var.E5();
        zw1Var.G3 = null;
        zw1Var.H3 = null;
        zw1Var.M3 = null;
        t7 t7Var = zw1Var.n0;
        if (zw1Var.m8()) {
            i = 2131745472;
        } else {
            i = 2131745440;
        }
        t7Var.setSearchFieldHint(on6.M0(i, null));
        zw1Var.n0.setSearchFieldCaption(null);
        zw1Var.Ld.a(false, true);
        zw1Var.Md.a(false, true);
        if (zw1Var.d0.N0() && TextUtils.isEmpty(zw1Var.d0.getSlowModeTimer()) && (((chat = zw1Var.e) == null || dg2.q(chat)) && !zw1Var.j8())) {
            t7 t7Var2 = zw1Var.m0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = zw1Var.j0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            ou2 ou2Var = zw1Var.i0;
            if (ou2Var != null) {
                ou2Var.b(true);
            }
            t7 t7Var3 = zw1Var.s0;
            if (t7Var3 != null && zw1Var.qa) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = zw1Var.t0;
            if (r6Var2 != null && zw1Var.ra) {
                r6Var2.e(8);
            }
            t7 t7Var4 = zw1Var.o0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = zw1Var.p0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
        } else {
            t7 t7Var6 = zw1Var.m0;
            if (t7Var6 != null) {
                t7Var6.setVisibility(0);
            }
            r6 r6Var3 = zw1Var.t0;
            if (r6Var3 != null && zw1Var.ra) {
                r6Var3.e(0);
            }
            t7 t7Var7 = zw1Var.o0;
            if (t7Var7 != null) {
                t7Var7.setVisibility(0);
            }
            t7 t7Var8 = zw1Var.s0;
            if (t7Var8 != null && zw1Var.qa) {
                t7Var8.setVisibility(0);
            }
            r6 r6Var4 = zw1Var.j0;
            if (r6Var4 != null) {
                r6Var4.e(8);
            }
            ou2 ou2Var2 = zw1Var.i0;
            if (ou2Var2 != null) {
                ou2Var2.b(false);
            }
        }
        if (zw1Var.I1 != null) {
            if (zw1Var.H1.a.getCurrentPosition() != 0) {
                zw1Var.H1.a.f(0, 0);
                zw1Var.K1 = true;
            } else {
                zw1Var.I1.h.clear();
            }
        }
        int i4 = zw1Var.j4;
        if (i4 == 3 || i4 == 8 || ((zw1Var.v4 == 0 && !muc.B(zw1Var.f)) || ((ug7Var = zw1Var.p4) != null && ug7Var.N1() < 10))) {
            zw1Var.n0.setVisibility(8);
        }
        zw1Var.u0 = false;
        zw1Var.Ld();
        l47 mediaDataController = zw1Var.getMediaDataController();
        mediaDataController.c1.clear();
        mediaDataController.d1.clear();
        mediaDataController.e1.clear();
        if (zw1Var.g4 == 3) {
            i3 = ((e) zw1Var).currentAccount;
            hq5.a(i3).b(3).a();
        } else {
            i2 = ((e) zw1Var).currentAccount;
            hq5 a = hq5.a(i2);
            a.b.a();
            a.c.a();
        }
        ip7 ip7Var = zw1Var.e4;
        if (ip7Var != null) {
            ip7Var.f();
        }
        zw1Var.hb();
        zw1Var.Vc(false);
        zw1Var.od(0, true);
        zw1Var.Od(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new pw1(this, (byte) 2));
        ofFloat.setInterpolator(i83.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        zw1Var.Kd.a(false, true);
        zw1Var.xd();
        zw1Var.I3 = null;
        zw1Var.yd();
        zw1Var.ld();
        zt1 zt1Var = zw1Var.G1;
        if (zt1Var != null) {
            zt1Var.d.P(new l72((byte) 2));
            zt1Var.h = 0L;
            zw1Var.G1.g(false);
        }
        lt1 lt1Var = zw1Var.H1;
        if (lt1Var != null) {
            lt1Var.b(false);
        }
        zw1Var.Pb(false);
    }

    @Override
    public final void i() {
        lt1 lt1Var;
        int i;
        zw1 zw1Var = this.b;
        boolean z = true;
        zw1Var.K3 = true;
        zw1Var.ld();
        zw1Var.yd();
        if (((zw1Var.v4 != 0 && zw1Var.j4 != 3) || muc.B(zw1Var.f)) && !zw1Var.od) {
            zw1Var.Fa(null);
        }
        if (zw1Var.n5) {
            zw1Var.saveKeyboardPositionBeforeTransition();
            if (!zw1Var.vb) {
                Activity parentActivity = zw1Var.getParentActivity();
                i = ((e) zw1Var).classGuid;
                cm.Y2(parentActivity, i);
            }
            cm.g3(new fq1(this, (byte) 11), 500L);
            pr5 pr5Var = zw1Var.y2;
            if (pr5Var != null) {
                pr5Var.f(true);
            }
            pr5 pr5Var2 = zw1Var.A2;
            if (pr5Var2 != null) {
                pr5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new pw1(this, (byte) 1));
        ofFloat.setInterpolator(i83.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        zt1 zt1Var = zw1Var.G1;
        if (zt1Var != null) {
            if (zw1Var.vb || !zt1Var.a() || zw1Var.M3 != null) {
                z = false;
            }
            zt1Var.g(z);
        }
        if (zw1Var.M3 != null && (lt1Var = zw1Var.H1) != null) {
            int currentPosition = lt1Var.a.getCurrentPosition();
            byte b = zw1Var.J1;
            if (currentPosition != b) {
                zw1Var.H1.a.f(b, b);
            }
        }
    }

    @Override
    public final void j(hp4 hp4Var) {
        zw1 zw1Var = this.b;
        zt1 zt1Var = zw1Var.G1;
        if (zt1Var != null) {
            zt1Var.d.P(new l72((byte) 2));
            zt1Var.h = 0L;
        }
        zw1Var.I3 = null;
        zw1Var.yd();
        zw1Var.ld();
        zw1Var.Pb(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        f6c f6cVar;
        zw1 zw1Var = this.b;
        boolean z = false;
        zw1Var.vd(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = zw1Var.L3;
        }
        zw1Var.L3 = str;
        if (!TextUtils.isEmpty(str) && (zw1Var.L3.startsWith("$") || zw1Var.L3.startsWith("#"))) {
            zw1Var.j6();
            if (zw1Var.L3.contains("@")) {
                String str2 = zw1Var.L3;
                f6cVar = ((e) zw1Var).resourceProvider;
                zw1Var.presentFragment(new yp5(str2, f6cVar));
                return;
            }
            if (zw1Var.M3 == null) {
                zw1Var.M3 = zw1Var.L3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new pw1(this, (byte) 0));
                ofFloat.setInterpolator(i83.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                zt1 zt1Var = zw1Var.G1;
                if (zt1Var != null) {
                    if (!zw1Var.vb && zt1Var.a() && zw1Var.M3 == null) {
                        z = true;
                    }
                    zt1Var.g(z);
                }
            }
            zw1Var.M3 = zw1Var.L3;
            zw1Var.j5(true);
            i2 = ((e) zw1Var).currentAccount;
            hq5.a(i2).c(zw1Var.M3);
            zw1Var.L1.f.O(true);
            View currentView = zw1Var.I1.getCurrentView();
            if (zw1Var.g4 == 3) {
                i4 = ((e) zw1Var).currentAccount;
                hq5.a(i4).b(3).a();
            } else {
                i3 = ((e) zw1Var).currentAccount;
                hq5 a = hq5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof ix1) {
                ((ix1) currentView).a.zd(zw1Var.M3);
            }
            zw1Var.xd();
            zw1Var.v2.e(true, true);
            zw1Var.tc(true);
            z = true;
        } else {
            zw1Var.M3 = null;
            lt1 lt1Var = zw1Var.H1;
            if (lt1Var != null) {
                lt1Var.b(false);
                zw1Var.xd();
            }
            lt1 lt1Var2 = zw1Var.H1;
            if (lt1Var2 != null && lt1Var2.a.getCurrentPosition() != 0) {
                zw1Var.H1.a.f(0, 0);
            }
        }
        lt1 lt1Var3 = zw1Var.H1;
        if (lt1Var3 != null) {
            lt1Var3.b(z);
        }
        l47 mediaDataController = zw1Var.getMediaDataController();
        String str3 = zw1Var.L3;
        long j = zw1Var.o6;
        long j2 = zw1Var.g7;
        i = ((e) zw1Var).classGuid;
        mediaDataController.a2(str3, j, j2, i, 0, zw1Var.v4, false, zw1Var.G3, zw1Var.H3, true, zw1Var.I3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        zw1 zw1Var = this.b;
        fo0 fo0Var = zw1Var.Md;
        if (zw1Var.M3 == null) {
            zw1Var.tc(false);
        }
        zw1Var.i6();
        if (zw1Var.F3) {
            zw1Var.a2.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, zw1Var.P6, true, true);
        } else if (zw1Var.G3 == null && zw1Var.H3 == null && zw1Var.l3 != null && TextUtils.equals(editTextBoldCursor.getText(), on6.M0(2131745370, null))) {
            zw1Var.l3.callOnClick();
        }
        if (zw1Var.M3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != fo0Var.f) {
                if (z) {
                    zw1Var.j6();
                }
                fo0Var.a(z, true);
                jt1 jt1Var = zw1Var.I1;
                if (jt1Var != null) {
                    jt1Var.E(0);
                }
                if (z) {
                    zw1Var.tc(true);
                }
                zw1Var.Vc(false);
            }
        }
    }

    @Override
    public final boolean m() {
        if (this.b.M3 == null) {
            return true;
        }
        return false;
    }
}
