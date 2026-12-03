package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class q4b extends lz0 implements zr7 {
    public final hi2 O1;
    public final FrameLayout P1;
    public final TLRPC.User Q1;
    public final Runnable R1;
    public kfc S1;
    public boolean T1;

    public q4b(Context context, rtb rtbVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, rtbVar);
        this.Q1 = user;
        this.R1 = runnable;
        this.q1 = 0.2f;
        ds7.f(this.a).b(this, ds7.x3);
        ds7.f(this.a).b(this, ds7.z3);
        F();
        lc9 lc9Var = this.j1;
        int i = this.s0;
        lc9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new c99(this, (byte) 12));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        p0(wtb.i5);
        hi2 hi2Var = new hi2(context, rtbVar, (byte) 6);
        this.O1 = hi2Var;
        ((TextView) hi2Var.c).setText(of6.M0(2131749370, null));
        ma6 ma6Var = (ma6) hi2Var.d;
        ma6Var.setText(TextUtils.concat(ol.T2(of6.a0(null, null, 2131749372, lhc.l(user))), " ", ol.E2(ol.Q2(of6.M0(2131749371, null).replace(' ', (char) 160), new Runnable(this) {
            public final q4b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                q4b q4bVar = this.b;
                switch (b) {
                    case 0:
                        nwa nwaVar = new nwa(q4bVar.getContext());
                        if (!ol.P1() && !ol.t1(q4bVar.f1) && (eVar = q4bVar.f1) != null) {
                            nwaVar.U(eVar);
                        }
                        nwaVar.show();
                        return;
                    default:
                        k11.u(q4bVar.getContext(), of6.M0(2131744609, null));
                        return;
                }
            }
        }), true)));
        ma6Var.setMaxWidth(ek5.a(ma6Var.getText(), ma6Var.getPaint()) + 1);
        this.k1.setTitle(E0());
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.q(user);
        ((af0) hi2Var.b).g(user, oc0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        ma6 ma6Var2 = new ma6(context, rtbVar);
        frameLayout.setPadding(0, ol.M(11.0f), 0, ol.M(11.0f));
        ma6Var2.setTextSize(1, 12.0f);
        uub.X(ma6Var2, wtb.B6, rtbVar);
        uub.G(ma6Var2, wtb.Xc, rtbVar);
        ma6Var2.setText(ol.O2(of6.M0(2131744610, null), -1, 0, new Runnable(this) {
            public final q4b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                q4b q4bVar = this.b;
                switch (b) {
                    case 0:
                        nwa nwaVar = new nwa(q4bVar.getContext());
                        if (!ol.P1() && !ol.t1(q4bVar.f1) && (eVar = q4bVar.f1) != null) {
                            nwaVar.U(eVar);
                        }
                        nwaVar.show();
                        return;
                    default:
                        k11.u(q4bVar.getContext(), of6.M0(2131744609, null));
                        return;
                }
            }
        }, null));
        ma6Var2.setGravity(17);
        ma6Var2.setMaxWidth(ek5.a(ma6Var2.getText(), ma6Var2.getPaint()));
        frameLayout.addView(ma6Var2, sye.e(-2, -1, 17));
        uub.h(wtb.h5, rtbVar, frameLayout);
        this.b.addView(new lm4(getContext()), sye.c(-1.0f, -1));
        kfc kfcVar = this.S1;
        if (kfcVar != null) {
            kfcVar.O(false);
        }
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(this.j1, getContext(), this.a, 0, true, new qn8(this, (byte) 26), this.H0);
        this.S1 = kfcVar;
        return kfcVar;
    }

    @Override
    public final void E() {
        super.E();
        ds7.f(this.a).n(this, ds7.x3);
        ds7.f(this.a).n(this, ds7.z3);
    }

    @Override
    public final CharSequence E0() {
        hi2 hi2Var = this.O1;
        if (hi2Var == null) {
            return null;
        }
        return ((TextView) hi2Var.c).getText();
    }

    public final void T0(bec becVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            u56 u56Var = LaunchActivity.H1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    t31 L = b41.b0(S).L(2131624222, of6.M0(2131744743, null), ol.T2(of6.G((int) becVar.C, "StarsGiftSentPopupInfo", lhc.l(this.Q1))), of6.M0(2131743190, null), new p37((byte) 5, j));
                    L.j = 5000;
                    L.k(true);
                    if (u56Var != null) {
                        u56Var.c(true);
                    }
                    b3b.v(this.a, false).Q(true);
                } else if (str != null) {
                    b41.b0(S).Q(2131624012, 36, of6.a0(null, null, 2131743519, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kfc kfcVar;
        if ((i == ds7.x3 || i == ds7.z3) && (kfcVar = this.S1) != null) {
            kfcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ns1 ns1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof bw1) {
            bw1 bw1Var = (bw1) Q;
            if (bw1Var.X7() && (ns1Var = bw1Var.a0) != null) {
                ns1Var.V();
            }
        }
        super.show();
    }
}
