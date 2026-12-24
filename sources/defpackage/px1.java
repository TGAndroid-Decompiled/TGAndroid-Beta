package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class px1 extends p7 {
    public float a;
    public final yx1 b;

    public px1(yx1 yx1Var) {
        this.b = yx1Var;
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
        yx1 yx1Var;
        yx1 yx1Var2 = this.b;
        if (!yx1Var2.Qd.f) {
            if (yx1Var2.N3 != null && yx1Var2.I1 != null) {
                View currentView = yx1Var2.J1.getCurrentView();
                if (currentView instanceof hy1) {
                    yx1Var = ((hy1) currentView).a;
                } else {
                    yx1Var = yx1Var2;
                }
                if (!yx1Var.Od.f) {
                    yx1Var.yc(true);
                    return false;
                }
                int currentPosition = yx1Var2.I1.a.getCurrentPosition();
                byte b = yx1Var2.K1;
                if (currentPosition != b) {
                    yx1Var2.I1.a.f(b, b);
                    return false;
                }
            } else if (yx1Var2.Od.f) {
                yx1Var2.yc(false);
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
        yx1 yx1Var = this.b;
        yx1Var.i6();
        if (yx1Var.H3 == null && yx1Var.I3 == null) {
            if (yx1Var.G3) {
                yx1Var.b2.getAdapter().U(null, 0, null, false, true);
                yx1Var.G3 = false;
                yx1Var.o0.P("", true);
            }
            t7 t7Var = yx1Var.o0;
            if (yx1Var.p8()) {
                i = 2131745427;
            } else {
                i = 2131745395;
            }
            t7Var.setSearchFieldHint(xo6.M0(i, null));
            yx1Var.l3.setVisibility(0);
            ImageView imageView = yx1Var.m3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            yx1Var.H3 = null;
            yx1Var.I3 = null;
            return;
        }
        ImageView imageView2 = yx1Var.m3;
        if (imageView2 != null) {
            imageView2.callOnClick();
        }
    }

    @Override
    public final void h() {
        int i;
        int i2;
        int i3;
        fi7 fi7Var;
        TLRPC.Chat chat;
        yx1 yx1Var = this.b;
        yx1Var.L3 = false;
        yx1Var.rd();
        yx1Var.Ed();
        ImageView imageView = yx1Var.l3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = yx1Var.m3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (yx1Var.G3) {
            yx1Var.b2.getAdapter().U(null, 0, null, false, true);
            yx1Var.G3 = false;
        }
        yx1Var.b2.setReversed(false);
        yx1Var.b2.getAdapter().o0 = false;
        yx1Var.E5();
        yx1Var.H3 = null;
        yx1Var.I3 = null;
        yx1Var.N3 = null;
        t7 t7Var = yx1Var.o0;
        if (yx1Var.p8()) {
            i = 2131745427;
        } else {
            i = 2131745395;
        }
        t7Var.setSearchFieldHint(xo6.M0(i, null));
        yx1Var.o0.setSearchFieldCaption(null);
        yx1Var.Pd.a(false, true);
        yx1Var.Qd.a(false, true);
        if (yx1Var.e0.O0() && TextUtils.isEmpty(yx1Var.e0.getSlowModeTimer()) && (((chat = yx1Var.e) == null || hh2.q(chat)) && !yx1Var.m8())) {
            t7 t7Var2 = yx1Var.n0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = yx1Var.k0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            rv2 rv2Var = yx1Var.j0;
            if (rv2Var != null) {
                rv2Var.b(true);
            }
            t7 t7Var3 = yx1Var.t0;
            if (t7Var3 != null && yx1Var.sa) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = yx1Var.u0;
            if (r6Var2 != null && yx1Var.ta) {
                r6Var2.e(8);
            }
            t7 t7Var4 = yx1Var.p0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = yx1Var.q0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
        } else {
            t7 t7Var6 = yx1Var.n0;
            if (t7Var6 != null) {
                t7Var6.setVisibility(0);
            }
            r6 r6Var3 = yx1Var.u0;
            if (r6Var3 != null && yx1Var.ta) {
                r6Var3.e(0);
            }
            t7 t7Var7 = yx1Var.p0;
            if (t7Var7 != null) {
                t7Var7.setVisibility(0);
            }
            t7 t7Var8 = yx1Var.t0;
            if (t7Var8 != null && yx1Var.sa) {
                t7Var8.setVisibility(0);
            }
            r6 r6Var4 = yx1Var.k0;
            if (r6Var4 != null) {
                r6Var4.e(8);
            }
            rv2 rv2Var2 = yx1Var.j0;
            if (rv2Var2 != null) {
                rv2Var2.b(false);
            }
        }
        if (yx1Var.J1 != null) {
            if (yx1Var.I1.a.getCurrentPosition() != 0) {
                yx1Var.I1.a.f(0, 0);
                yx1Var.L1 = true;
            } else {
                yx1Var.J1.h.clear();
            }
        }
        int i4 = yx1Var.k4;
        if (i4 == 3 || i4 == 8 || ((yx1Var.w4 == 0 && !uwc.B(yx1Var.f)) || ((fi7Var = yx1Var.q4) != null && fi7Var.Q1() < 10))) {
            yx1Var.o0.setVisibility(8);
        }
        yx1Var.v0 = false;
        yx1Var.Rd();
        x57 mediaDataController = yx1Var.getMediaDataController();
        mediaDataController.c1.clear();
        mediaDataController.d1.clear();
        mediaDataController.e1.clear();
        if (yx1Var.h4 == 3) {
            i3 = ((e) yx1Var).currentAccount;
            or5.a(i3).b(3).a();
        } else {
            i2 = ((e) yx1Var).currentAccount;
            or5 a = or5.a(i2);
            a.b.a();
            a.c.a();
        }
        tq7 tq7Var = yx1Var.f4;
        if (tq7Var != null) {
            tq7Var.f();
        }
        yx1Var.kb();
        yx1Var.bd(false);
        yx1Var.ud(0, true);
        yx1Var.Ud(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new ox1(this, (byte) 2));
        ofFloat.setInterpolator(m93.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        yx1Var.Od.a(false, true);
        yx1Var.Dd();
        yx1Var.J3 = null;
        yx1Var.Ed();
        yx1Var.rd();
        wu1 wu1Var = yx1Var.H1;
        if (wu1Var != null) {
            wu1Var.d.P(new i82((byte) 2));
            wu1Var.h = 0L;
            yx1Var.H1.g(false);
        }
        ju1 ju1Var = yx1Var.I1;
        if (ju1Var != null) {
            ju1Var.b(false);
        }
        yx1Var.Sb(false);
    }

    @Override
    public final void i() {
        ju1 ju1Var;
        int i;
        yx1 yx1Var = this.b;
        boolean z = true;
        yx1Var.L3 = true;
        yx1Var.rd();
        yx1Var.Ed();
        if (((yx1Var.w4 != 0 && yx1Var.k4 != 3) || uwc.B(yx1Var.f)) && !yx1Var.sd) {
            yx1Var.Ia(null);
        }
        if (yx1Var.o5) {
            yx1Var.saveKeyboardPositionBeforeTransition();
            if (!yx1Var.xb) {
                Activity parentActivity = yx1Var.getParentActivity();
                i = ((e) yx1Var).classGuid;
                cn.Z2(parentActivity, i);
            }
            cn.h3(new zq1(this, (byte) 13), 500L);
            ws5 ws5Var = yx1Var.z2;
            if (ws5Var != null) {
                ws5Var.f(true);
            }
            ws5 ws5Var2 = yx1Var.B2;
            if (ws5Var2 != null) {
                ws5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new ox1(this, (byte) 1));
        ofFloat.setInterpolator(m93.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        wu1 wu1Var = yx1Var.H1;
        if (wu1Var != null) {
            if (yx1Var.xb || !wu1Var.a() || yx1Var.N3 != null) {
                z = false;
            }
            wu1Var.g(z);
        }
        if (yx1Var.N3 != null && (ju1Var = yx1Var.I1) != null) {
            int currentPosition = ju1Var.a.getCurrentPosition();
            byte b = yx1Var.K1;
            if (currentPosition != b) {
                yx1Var.I1.a.f(b, b);
            }
        }
    }

    @Override
    public final void j(nq4 nq4Var) {
        yx1 yx1Var = this.b;
        wu1 wu1Var = yx1Var.H1;
        if (wu1Var != null) {
            wu1Var.d.P(new i82((byte) 2));
            wu1Var.h = 0L;
        }
        yx1Var.J3 = null;
        yx1Var.Ed();
        yx1Var.rd();
        yx1Var.Sb(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        h8c h8cVar;
        yx1 yx1Var = this.b;
        boolean z = false;
        yx1Var.Bd(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = yx1Var.M3;
        }
        yx1Var.M3 = str;
        if (!TextUtils.isEmpty(str) && (yx1Var.M3.startsWith("$") || yx1Var.M3.startsWith("#"))) {
            yx1Var.j6();
            if (yx1Var.M3.contains("@")) {
                String str2 = yx1Var.M3;
                h8cVar = ((e) yx1Var).resourceProvider;
                yx1Var.presentFragment(new fr5(str2, h8cVar));
                return;
            }
            if (yx1Var.N3 == null) {
                yx1Var.N3 = yx1Var.M3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new ox1(this, (byte) 0));
                ofFloat.setInterpolator(m93.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                wu1 wu1Var = yx1Var.H1;
                if (wu1Var != null) {
                    if (!yx1Var.xb && wu1Var.a() && yx1Var.N3 == null) {
                        z = true;
                    }
                    wu1Var.g(z);
                }
            }
            yx1Var.N3 = yx1Var.M3;
            yx1Var.j5(true);
            i2 = ((e) yx1Var).currentAccount;
            or5.a(i2).c(yx1Var.N3);
            yx1Var.M1.f.O(true);
            View currentView = yx1Var.J1.getCurrentView();
            if (yx1Var.h4 == 3) {
                i4 = ((e) yx1Var).currentAccount;
                or5.a(i4).b(3).a();
            } else {
                i3 = ((e) yx1Var).currentAccount;
                or5 a = or5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof hy1) {
                ((hy1) currentView).a.Fd(yx1Var.N3);
            }
            yx1Var.Dd();
            yx1Var.w2.e(true, true);
            yx1Var.yc(true);
            z = true;
        } else {
            yx1Var.N3 = null;
            ju1 ju1Var = yx1Var.I1;
            if (ju1Var != null) {
                ju1Var.b(false);
                yx1Var.Dd();
            }
            ju1 ju1Var2 = yx1Var.I1;
            if (ju1Var2 != null && ju1Var2.a.getCurrentPosition() != 0) {
                yx1Var.I1.a.f(0, 0);
            }
        }
        ju1 ju1Var3 = yx1Var.I1;
        if (ju1Var3 != null) {
            ju1Var3.b(z);
        }
        x57 mediaDataController = yx1Var.getMediaDataController();
        String str3 = yx1Var.M3;
        long j = yx1Var.p6;
        long j2 = yx1Var.h7;
        i = ((e) yx1Var).classGuid;
        mediaDataController.b2(str3, j, j2, i, 0, yx1Var.w4, false, yx1Var.H3, yx1Var.I3, true, yx1Var.J3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        yx1 yx1Var = this.b;
        fp0 fp0Var = yx1Var.Qd;
        if (yx1Var.N3 == null) {
            yx1Var.yc(false);
        }
        yx1Var.i6();
        if (yx1Var.G3) {
            yx1Var.b2.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, yx1Var.Q6, true, true);
        } else if (yx1Var.H3 == null && yx1Var.I3 == null && yx1Var.m3 != null && TextUtils.equals(editTextBoldCursor.getText(), xo6.M0(2131745325, null))) {
            yx1Var.m3.callOnClick();
        }
        if (yx1Var.N3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != fp0Var.f) {
                if (z) {
                    yx1Var.j6();
                }
                fp0Var.a(z, true);
                gu1 gu1Var = yx1Var.J1;
                if (gu1Var != null) {
                    gu1Var.E(0);
                }
                if (z) {
                    yx1Var.yc(true);
                }
                yx1Var.bd(false);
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
