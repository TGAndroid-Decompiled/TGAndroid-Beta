package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sv1 extends n7 {
    public float a;
    public final bw1 b;

    public sv1(bw1 bw1Var) {
        this.b = bw1Var;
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
        bw1 bw1Var;
        bw1 bw1Var2 = this.b;
        if (!bw1Var2.Ad.f) {
            if (bw1Var2.J3 != null && bw1Var2.E1 != null) {
                View currentView = bw1Var2.F1.getCurrentView();
                if (currentView instanceof jw1) {
                    bw1Var = ((jw1) currentView).a;
                } else {
                    bw1Var = bw1Var2;
                }
                if (!bw1Var.yd.f) {
                    bw1Var.nc(true);
                    return false;
                }
                int currentPosition = bw1Var2.E1.a.getCurrentPosition();
                byte b = bw1Var2.G1;
                if (currentPosition != b) {
                    bw1Var2.E1.a.e(b, b);
                    return false;
                }
            } else if (bw1Var2.yd.f) {
                bw1Var2.nc(false);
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
        bw1 bw1Var = this.b;
        bw1Var.c6();
        if (bw1Var.D3 == null && bw1Var.E3 == null) {
            if (bw1Var.C3) {
                bw1Var.X1.getAdapter().U(null, 0, null, false, true);
                bw1Var.C3 = false;
                bw1Var.k0.P("", true);
            }
            r7 r7Var = bw1Var.k0;
            if (bw1Var.i8()) {
                i = 2131745583;
            } else {
                i = 2131745551;
            }
            r7Var.setSearchFieldHint(of6.M0(i, null));
            bw1Var.h3.setVisibility(0);
            ImageView imageView = bw1Var.i3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            bw1Var.D3 = null;
            bw1Var.E3 = null;
            return;
        }
        ImageView imageView2 = bw1Var.i3;
        if (imageView2 != null) {
            imageView2.callOnClick();
        }
    }

    @Override
    public final void h() {
        int i;
        int i2;
        int i3;
        s87 s87Var;
        TLRPC.Chat chat;
        bw1 bw1Var = this.b;
        bw1Var.H3 = false;
        bw1Var.dd();
        bw1Var.qd();
        ImageView imageView = bw1Var.h3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = bw1Var.i3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (bw1Var.C3) {
            bw1Var.X1.getAdapter().U(null, 0, null, false, true);
            bw1Var.C3 = false;
        }
        bw1Var.X1.setReversed(false);
        bw1Var.X1.getAdapter().l0 = false;
        bw1Var.y5();
        bw1Var.D3 = null;
        bw1Var.E3 = null;
        bw1Var.J3 = null;
        r7 r7Var = bw1Var.k0;
        if (bw1Var.i8()) {
            i = 2131745583;
        } else {
            i = 2131745551;
        }
        r7Var.setSearchFieldHint(of6.M0(i, null));
        bw1Var.k0.setSearchFieldCaption(null);
        bw1Var.zd.a(false, true);
        bw1Var.Ad.a(false, true);
        if (bw1Var.a0.L0() && TextUtils.isEmpty(bw1Var.a0.getSlowModeTimer()) && (((chat = bw1Var.e) == null || ne2.q(chat)) && !bw1Var.f8())) {
            r7 r7Var2 = bw1Var.j0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            q6 q6Var = bw1Var.g0;
            if (q6Var != null) {
                q6Var.e(0);
            }
            os2 os2Var = bw1Var.f0;
            if (os2Var != null) {
                os2Var.b(true);
            }
            r7 r7Var3 = bw1Var.p0;
            if (r7Var3 != null && bw1Var.ja) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = bw1Var.q0;
            if (q6Var2 != null && bw1Var.ka) {
                q6Var2.e(8);
            }
            r7 r7Var4 = bw1Var.l0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = bw1Var.m0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
        } else {
            r7 r7Var6 = bw1Var.j0;
            if (r7Var6 != null) {
                r7Var6.setVisibility(0);
            }
            q6 q6Var3 = bw1Var.q0;
            if (q6Var3 != null && bw1Var.ka) {
                q6Var3.e(0);
            }
            r7 r7Var7 = bw1Var.l0;
            if (r7Var7 != null) {
                r7Var7.setVisibility(0);
            }
            r7 r7Var8 = bw1Var.p0;
            if (r7Var8 != null && bw1Var.ja) {
                r7Var8.setVisibility(0);
            }
            q6 q6Var4 = bw1Var.g0;
            if (q6Var4 != null) {
                q6Var4.e(8);
            }
            os2 os2Var2 = bw1Var.f0;
            if (os2Var2 != null) {
                os2Var2.b(false);
            }
        }
        if (bw1Var.F1 != null) {
            if (bw1Var.E1.a.getCurrentPosition() != 0) {
                bw1Var.E1.a.e(0, 0);
                bw1Var.H1 = true;
            } else {
                bw1Var.F1.h.clear();
            }
        }
        int i4 = bw1Var.g4;
        if (i4 == 3 || i4 == 8 || ((bw1Var.s4 == 0 && !lhc.B(bw1Var.f)) || ((s87Var = bw1Var.m4) != null && s87Var.M1() < 10))) {
            bw1Var.k0.setVisibility(8);
        }
        bw1Var.r0 = false;
        bw1Var.Dd();
        gw6 mediaDataController = bw1Var.getMediaDataController();
        mediaDataController.Z0.clear();
        mediaDataController.a1.clear();
        mediaDataController.b1.clear();
        if (bw1Var.d4 == 3) {
            i3 = ((e) bw1Var).currentAccount;
            wi5.a(i3).b(3).a();
        } else {
            i2 = ((e) bw1Var).currentAccount;
            wi5 a = wi5.a(i2);
            a.b.a();
            a.c.a();
        }
        ch7 ch7Var = bw1Var.b4;
        if (ch7Var != null) {
            ch7Var.f();
        }
        bw1Var.db();
        bw1Var.Pc(false);
        bw1Var.gd(0, true);
        bw1Var.Gd(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new rv1(this, (byte) 2));
        ofFloat.setInterpolator(j63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        bw1Var.yd.a(false, true);
        bw1Var.pd();
        bw1Var.F3 = null;
        bw1Var.qd();
        bw1Var.dd();
        zs1 zs1Var = bw1Var.D1;
        if (zs1Var != null) {
            zs1Var.d.N(new d62((byte) 2));
            zs1Var.h = 0L;
            bw1Var.D1.g(false);
        }
        ks1 ks1Var = bw1Var.E1;
        if (ks1Var != null) {
            ks1Var.b(false);
        }
        bw1Var.Jb(false);
    }

    @Override
    public final void i() {
        ks1 ks1Var;
        int i;
        bw1 bw1Var = this.b;
        boolean z = true;
        bw1Var.H3 = true;
        bw1Var.dd();
        bw1Var.qd();
        if (((bw1Var.s4 != 0 && bw1Var.g4 != 3) || lhc.B(bw1Var.f)) && !bw1Var.cd) {
            bw1Var.Ba(null);
        }
        if (bw1Var.k5) {
            bw1Var.saveKeyboardPositionBeforeTransition();
            if (!bw1Var.ob) {
                Activity parentActivity = bw1Var.getParentActivity();
                i = ((e) bw1Var).classGuid;
                ol.W2(parentActivity, i);
            }
            ol.e3(new ap1(this, (byte) 12), 500L);
            ek5 ek5Var = bw1Var.v2;
            if (ek5Var != null) {
                ek5Var.f(true);
            }
            ek5 ek5Var2 = bw1Var.x2;
            if (ek5Var2 != null) {
                ek5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new rv1(this, (byte) 1));
        ofFloat.setInterpolator(j63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        zs1 zs1Var = bw1Var.D1;
        if (zs1Var != null) {
            if (bw1Var.ob || !zs1Var.a() || bw1Var.J3 != null) {
                z = false;
            }
            zs1Var.g(z);
        }
        if (bw1Var.J3 != null && (ks1Var = bw1Var.E1) != null) {
            int currentPosition = ks1Var.a.getCurrentPosition();
            byte b = bw1Var.G1;
            if (currentPosition != b) {
                bw1Var.E1.a.e(b, b);
            }
        }
    }

    @Override
    public final void j(jk4 jk4Var) {
        bw1 bw1Var = this.b;
        zs1 zs1Var = bw1Var.D1;
        if (zs1Var != null) {
            zs1Var.d.N(new d62((byte) 2));
            zs1Var.h = 0L;
        }
        bw1Var.F3 = null;
        bw1Var.qd();
        bw1Var.dd();
        bw1Var.Jb(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        rtb rtbVar;
        bw1 bw1Var = this.b;
        boolean z = false;
        bw1Var.nd(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = bw1Var.I3;
        }
        bw1Var.I3 = str;
        if (!TextUtils.isEmpty(str) && (bw1Var.I3.startsWith("$") || bw1Var.I3.startsWith("#"))) {
            bw1Var.d6();
            if (bw1Var.I3.contains("@")) {
                String str2 = bw1Var.I3;
                rtbVar = ((e) bw1Var).resourceProvider;
                bw1Var.presentFragment(new ni5(str2, rtbVar));
                return;
            }
            if (bw1Var.J3 == null) {
                bw1Var.J3 = bw1Var.I3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new rv1(this, (byte) 0));
                ofFloat.setInterpolator(j63.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                zs1 zs1Var = bw1Var.D1;
                if (zs1Var != null) {
                    if (!bw1Var.ob && zs1Var.a() && bw1Var.J3 == null) {
                        z = true;
                    }
                    zs1Var.g(z);
                }
            }
            bw1Var.J3 = bw1Var.I3;
            bw1Var.d5(true);
            i2 = ((e) bw1Var).currentAccount;
            wi5.a(i2).c(bw1Var.J3);
            bw1Var.I1.f.O(true);
            View currentView = bw1Var.F1.getCurrentView();
            if (bw1Var.d4 == 3) {
                i4 = ((e) bw1Var).currentAccount;
                wi5.a(i4).b(3).a();
            } else {
                i3 = ((e) bw1Var).currentAccount;
                wi5 a = wi5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof jw1) {
                ((jw1) currentView).a.rd(bw1Var.J3);
            }
            bw1Var.pd();
            bw1Var.s2.e(true, true);
            bw1Var.nc(true);
            z = true;
        } else {
            bw1Var.J3 = null;
            ks1 ks1Var = bw1Var.E1;
            if (ks1Var != null) {
                ks1Var.b(false);
                bw1Var.pd();
            }
            ks1 ks1Var2 = bw1Var.E1;
            if (ks1Var2 != null && ks1Var2.a.getCurrentPosition() != 0) {
                bw1Var.E1.a.e(0, 0);
            }
        }
        ks1 ks1Var3 = bw1Var.E1;
        if (ks1Var3 != null) {
            ks1Var3.b(z);
        }
        gw6 mediaDataController = bw1Var.getMediaDataController();
        String str3 = bw1Var.I3;
        long j = bw1Var.l6;
        long j2 = bw1Var.d7;
        i = ((e) bw1Var).classGuid;
        mediaDataController.a2(str3, j, j2, i, 0, bw1Var.s4, false, bw1Var.D3, bw1Var.E3, true, bw1Var.F3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        bw1 bw1Var = this.b;
        cn0 cn0Var = bw1Var.Ad;
        if (bw1Var.J3 == null) {
            bw1Var.nc(false);
        }
        bw1Var.c6();
        if (bw1Var.C3) {
            bw1Var.X1.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, bw1Var.M6, true, true);
        } else if (bw1Var.D3 == null && bw1Var.E3 == null && bw1Var.i3 != null && TextUtils.equals(editTextBoldCursor.getText(), of6.M0(2131745481, null))) {
            bw1Var.i3.callOnClick();
        }
        if (bw1Var.J3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != cn0Var.f) {
                if (z) {
                    bw1Var.d6();
                }
                cn0Var.a(z, true);
                is1 is1Var = bw1Var.F1;
                if (is1Var != null) {
                    is1Var.D(0);
                }
                if (z) {
                    bw1Var.nc(true);
                }
                bw1Var.Pc(false);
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
