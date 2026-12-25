package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class nx1 extends p7 {
    public float a;
    public final wx1 b;

    public nx1(wx1 wx1Var) {
        this.b = wx1Var;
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
        wx1 wx1Var;
        wx1 wx1Var2 = this.b;
        if (!wx1Var2.Qd.f) {
            if (wx1Var2.N3 != null && wx1Var2.I1 != null) {
                View currentView = wx1Var2.J1.getCurrentView();
                if (currentView instanceof fy1) {
                    wx1Var = ((fy1) currentView).a;
                } else {
                    wx1Var = wx1Var2;
                }
                if (!wx1Var.Od.f) {
                    wx1Var.zc(true);
                    return false;
                }
                int currentPosition = wx1Var2.I1.a.getCurrentPosition();
                byte b = wx1Var2.K1;
                if (currentPosition != b) {
                    wx1Var2.I1.a.f(b, b);
                    return false;
                }
            } else if (wx1Var2.Od.f) {
                wx1Var2.zc(false);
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
        wx1 wx1Var = this.b;
        wx1Var.i6();
        if (wx1Var.H3 == null && wx1Var.I3 == null) {
            if (wx1Var.G3) {
                wx1Var.b2.getAdapter().U(null, 0, null, false, true);
                wx1Var.G3 = false;
                wx1Var.o0.P("", true);
            }
            t7 t7Var = wx1Var.o0;
            if (wx1Var.q8()) {
                i = 2131745430;
            } else {
                i = 2131745398;
            }
            t7Var.setSearchFieldHint(uo6.M0(i, null));
            wx1Var.l3.setVisibility(0);
            ImageView imageView = wx1Var.m3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            wx1Var.H3 = null;
            wx1Var.I3 = null;
            return;
        }
        ImageView imageView2 = wx1Var.m3;
        if (imageView2 != null) {
            imageView2.callOnClick();
        }
    }

    @Override
    public final void h() {
        int i;
        int i2;
        int i3;
        qh7 qh7Var;
        TLRPC.Chat chat;
        wx1 wx1Var = this.b;
        wx1Var.L3 = false;
        wx1Var.sd();
        wx1Var.Fd();
        ImageView imageView = wx1Var.l3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = wx1Var.m3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (wx1Var.G3) {
            wx1Var.b2.getAdapter().U(null, 0, null, false, true);
            wx1Var.G3 = false;
        }
        wx1Var.b2.setReversed(false);
        wx1Var.b2.getAdapter().o0 = false;
        wx1Var.E5();
        wx1Var.H3 = null;
        wx1Var.I3 = null;
        wx1Var.N3 = null;
        t7 t7Var = wx1Var.o0;
        if (wx1Var.q8()) {
            i = 2131745430;
        } else {
            i = 2131745398;
        }
        t7Var.setSearchFieldHint(uo6.M0(i, null));
        wx1Var.o0.setSearchFieldCaption(null);
        wx1Var.Pd.a(false, true);
        wx1Var.Qd.a(false, true);
        if (wx1Var.e0.O0() && TextUtils.isEmpty(wx1Var.e0.getSlowModeTimer()) && (((chat = wx1Var.e) == null || fh2.q(chat)) && !wx1Var.n8())) {
            t7 t7Var2 = wx1Var.n0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = wx1Var.k0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            pv2 pv2Var = wx1Var.j0;
            if (pv2Var != null) {
                pv2Var.b(true);
            }
            t7 t7Var3 = wx1Var.t0;
            if (t7Var3 != null && wx1Var.sa) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = wx1Var.u0;
            if (r6Var2 != null && wx1Var.ta) {
                r6Var2.e(8);
            }
            t7 t7Var4 = wx1Var.p0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = wx1Var.q0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
        } else {
            t7 t7Var6 = wx1Var.n0;
            if (t7Var6 != null) {
                t7Var6.setVisibility(0);
            }
            r6 r6Var3 = wx1Var.u0;
            if (r6Var3 != null && wx1Var.ta) {
                r6Var3.e(0);
            }
            t7 t7Var7 = wx1Var.p0;
            if (t7Var7 != null) {
                t7Var7.setVisibility(0);
            }
            t7 t7Var8 = wx1Var.t0;
            if (t7Var8 != null && wx1Var.sa) {
                t7Var8.setVisibility(0);
            }
            r6 r6Var4 = wx1Var.k0;
            if (r6Var4 != null) {
                r6Var4.e(8);
            }
            pv2 pv2Var2 = wx1Var.j0;
            if (pv2Var2 != null) {
                pv2Var2.b(false);
            }
        }
        if (wx1Var.J1 != null) {
            if (wx1Var.I1.a.getCurrentPosition() != 0) {
                wx1Var.I1.a.f(0, 0);
                wx1Var.L1 = true;
            } else {
                wx1Var.J1.h.clear();
            }
        }
        int i4 = wx1Var.k4;
        if (i4 == 3 || i4 == 8 || ((wx1Var.w4 == 0 && !lvc.B(wx1Var.f)) || ((qh7Var = wx1Var.q4) != null && qh7Var.Q1() < 10))) {
            wx1Var.o0.setVisibility(8);
        }
        wx1Var.v0 = false;
        wx1Var.Sd();
        i57 mediaDataController = wx1Var.getMediaDataController();
        mediaDataController.c1.clear();
        mediaDataController.d1.clear();
        mediaDataController.e1.clear();
        if (wx1Var.h4 == 3) {
            i3 = ((e) wx1Var).currentAccount;
            kr5.a(i3).b(3).a();
        } else {
            i2 = ((e) wx1Var).currentAccount;
            kr5 a = kr5.a(i2);
            a.b.a();
            a.c.a();
        }
        gq7 gq7Var = wx1Var.f4;
        if (gq7Var != null) {
            gq7Var.f();
        }
        wx1Var.lb();
        wx1Var.cd(false);
        wx1Var.vd(0, true);
        wx1Var.Vd(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new mx1(this, (byte) 2));
        ofFloat.setInterpolator(k93.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        wx1Var.Od.a(false, true);
        wx1Var.Ed();
        wx1Var.J3 = null;
        wx1Var.Fd();
        wx1Var.sd();
        uu1 uu1Var = wx1Var.H1;
        if (uu1Var != null) {
            uu1Var.d.P(new g82((byte) 2));
            uu1Var.h = 0L;
            wx1Var.H1.g(false);
        }
        hu1 hu1Var = wx1Var.I1;
        if (hu1Var != null) {
            hu1Var.b(false);
        }
        wx1Var.Tb(false);
    }

    @Override
    public final void i() {
        hu1 hu1Var;
        int i;
        wx1 wx1Var = this.b;
        boolean z = true;
        wx1Var.L3 = true;
        wx1Var.sd();
        wx1Var.Fd();
        if (((wx1Var.w4 != 0 && wx1Var.k4 != 3) || lvc.B(wx1Var.f)) && !wx1Var.sd) {
            wx1Var.Ja(null);
        }
        if (wx1Var.o5) {
            wx1Var.saveKeyboardPositionBeforeTransition();
            if (!wx1Var.xb) {
                Activity parentActivity = wx1Var.getParentActivity();
                i = ((e) wx1Var).classGuid;
                cn.Z2(parentActivity, i);
            }
            cn.h3(new xq1(this, (byte) 13), 500L);
            ss5 ss5Var = wx1Var.z2;
            if (ss5Var != null) {
                ss5Var.f(true);
            }
            ss5 ss5Var2 = wx1Var.B2;
            if (ss5Var2 != null) {
                ss5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new mx1(this, (byte) 1));
        ofFloat.setInterpolator(k93.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        uu1 uu1Var = wx1Var.H1;
        if (uu1Var != null) {
            if (wx1Var.xb || !uu1Var.a() || wx1Var.N3 != null) {
                z = false;
            }
            uu1Var.g(z);
        }
        if (wx1Var.N3 != null && (hu1Var = wx1Var.I1) != null) {
            int currentPosition = hu1Var.a.getCurrentPosition();
            byte b = wx1Var.K1;
            if (currentPosition != b) {
                wx1Var.I1.a.f(b, b);
            }
        }
    }

    @Override
    public final void j(lq4 lq4Var) {
        wx1 wx1Var = this.b;
        uu1 uu1Var = wx1Var.H1;
        if (uu1Var != null) {
            uu1Var.d.P(new g82((byte) 2));
            uu1Var.h = 0L;
        }
        wx1Var.J3 = null;
        wx1Var.Fd();
        wx1Var.sd();
        wx1Var.Tb(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        z6c z6cVar;
        wx1 wx1Var = this.b;
        boolean z = false;
        wx1Var.Cd(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = wx1Var.M3;
        }
        wx1Var.M3 = str;
        if (!TextUtils.isEmpty(str) && (wx1Var.M3.startsWith("$") || wx1Var.M3.startsWith("#"))) {
            wx1Var.j6();
            if (wx1Var.M3.contains("@")) {
                String str2 = wx1Var.M3;
                z6cVar = ((e) wx1Var).resourceProvider;
                wx1Var.presentFragment(new br5(str2, z6cVar));
                return;
            }
            if (wx1Var.N3 == null) {
                wx1Var.N3 = wx1Var.M3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new mx1(this, (byte) 0));
                ofFloat.setInterpolator(k93.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                uu1 uu1Var = wx1Var.H1;
                if (uu1Var != null) {
                    if (!wx1Var.xb && uu1Var.a() && wx1Var.N3 == null) {
                        z = true;
                    }
                    uu1Var.g(z);
                }
            }
            wx1Var.N3 = wx1Var.M3;
            wx1Var.j5(true);
            i2 = ((e) wx1Var).currentAccount;
            kr5.a(i2).c(wx1Var.N3);
            wx1Var.M1.f.O(true);
            View currentView = wx1Var.J1.getCurrentView();
            if (wx1Var.h4 == 3) {
                i4 = ((e) wx1Var).currentAccount;
                kr5.a(i4).b(3).a();
            } else {
                i3 = ((e) wx1Var).currentAccount;
                kr5 a = kr5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof fy1) {
                ((fy1) currentView).a.Gd(wx1Var.N3);
            }
            wx1Var.Ed();
            wx1Var.w2.e(true, true);
            wx1Var.zc(true);
            z = true;
        } else {
            wx1Var.N3 = null;
            hu1 hu1Var = wx1Var.I1;
            if (hu1Var != null) {
                hu1Var.b(false);
                wx1Var.Ed();
            }
            hu1 hu1Var2 = wx1Var.I1;
            if (hu1Var2 != null && hu1Var2.a.getCurrentPosition() != 0) {
                wx1Var.I1.a.f(0, 0);
            }
        }
        hu1 hu1Var3 = wx1Var.I1;
        if (hu1Var3 != null) {
            hu1Var3.b(z);
        }
        i57 mediaDataController = wx1Var.getMediaDataController();
        String str3 = wx1Var.M3;
        long j = wx1Var.p6;
        long j2 = wx1Var.h7;
        i = ((e) wx1Var).classGuid;
        mediaDataController.b2(str3, j, j2, i, 0, wx1Var.w4, false, wx1Var.H3, wx1Var.I3, true, wx1Var.J3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        wx1 wx1Var = this.b;
        ep0 ep0Var = wx1Var.Qd;
        if (wx1Var.N3 == null) {
            wx1Var.zc(false);
        }
        wx1Var.i6();
        if (wx1Var.G3) {
            wx1Var.b2.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, wx1Var.Q6, true, true);
        } else if (wx1Var.H3 == null && wx1Var.I3 == null && wx1Var.m3 != null && TextUtils.equals(editTextBoldCursor.getText(), uo6.M0(2131745328, null))) {
            wx1Var.m3.callOnClick();
        }
        if (wx1Var.N3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != ep0Var.f) {
                if (z) {
                    wx1Var.j6();
                }
                ep0Var.a(z, true);
                eu1 eu1Var = wx1Var.J1;
                if (eu1Var != null) {
                    eu1Var.E(0);
                }
                if (z) {
                    wx1Var.zc(true);
                }
                wx1Var.cd(false);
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
