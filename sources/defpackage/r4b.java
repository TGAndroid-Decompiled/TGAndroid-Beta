package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r4b extends lz0 implements as7 {
    public final hi2 O1;
    public final FrameLayout P1;
    public final TLRPC.User Q1;
    public final Runnable R1;
    public lfc S1;
    public boolean T1;

    public r4b(Context context, stb stbVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, stbVar);
        this.Q1 = user;
        this.R1 = runnable;
        this.q1 = 0.2f;
        es7.f(this.a).b(this, es7.x3);
        es7.f(this.a).b(this, es7.z3);
        F();
        mc9 mc9Var = this.j1;
        int i = this.s0;
        mc9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new d99(this, (byte) 12));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        p0(xtb.i5);
        hi2 hi2Var = new hi2(context, stbVar, (byte) 6);
        this.O1 = hi2Var;
        ((TextView) hi2Var.c).setText(pf6.M0(2131749370, null));
        na6 na6Var = (na6) hi2Var.d;
        na6Var.setText(TextUtils.concat(ol.T2(pf6.a0(null, null, 2131749372, mhc.l(user))), " ", ol.E2(ol.Q2(pf6.M0(2131749371, null).replace(' ', (char) 160), new Runnable(this) {
            public final r4b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                r4b r4bVar = this.b;
                switch (b) {
                    case 0:
                        owa owaVar = new owa(r4bVar.getContext());
                        if (!ol.P1() && !ol.t1(r4bVar.f1) && (eVar = r4bVar.f1) != null) {
                            owaVar.U(eVar);
                        }
                        owaVar.show();
                        return;
                    default:
                        k11.u(r4bVar.getContext(), pf6.M0(2131744609, null));
                        return;
                }
            }
        }), true)));
        na6Var.setMaxWidth(fk5.a(na6Var.getText(), na6Var.getPaint()) + 1);
        this.k1.setTitle(E0());
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.q(user);
        ((af0) hi2Var.b).g(user, oc0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        na6 na6Var2 = new na6(context, stbVar);
        frameLayout.setPadding(0, ol.M(11.0f), 0, ol.M(11.0f));
        na6Var2.setTextSize(1, 12.0f);
        vub.X(na6Var2, xtb.B6, stbVar);
        vub.G(na6Var2, xtb.Xc, stbVar);
        na6Var2.setText(ol.O2(pf6.M0(2131744610, null), -1, 0, new Runnable(this) {
            public final r4b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                r4b r4bVar = this.b;
                switch (b) {
                    case 0:
                        owa owaVar = new owa(r4bVar.getContext());
                        if (!ol.P1() && !ol.t1(r4bVar.f1) && (eVar = r4bVar.f1) != null) {
                            owaVar.U(eVar);
                        }
                        owaVar.show();
                        return;
                    default:
                        k11.u(r4bVar.getContext(), pf6.M0(2131744609, null));
                        return;
                }
            }
        }, null));
        na6Var2.setGravity(17);
        na6Var2.setMaxWidth(fk5.a(na6Var2.getText(), na6Var2.getPaint()));
        frameLayout.addView(na6Var2, tye.e(-2, -1, 17));
        vub.h(xtb.h5, stbVar, frameLayout);
        this.b.addView(new mm4(getContext()), tye.c(-1.0f, -1));
        lfc lfcVar = this.S1;
        if (lfcVar != null) {
            lfcVar.O(false);
        }
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, true, new rn8(this, (byte) 26), this.H0);
        this.S1 = lfcVar;
        return lfcVar;
    }

    @Override
    public final void E() {
        super.E();
        es7.f(this.a).n(this, es7.x3);
        es7.f(this.a).n(this, es7.z3);
    }

    @Override
    public final CharSequence E0() {
        hi2 hi2Var = this.O1;
        if (hi2Var == null) {
            return null;
        }
        return ((TextView) hi2Var.c).getText();
    }

    public final void T0(cec cecVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            v56 v56Var = LaunchActivity.H1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    t31 L = b41.b0(S).L(2131624222, pf6.M0(2131744743, null), ol.T2(pf6.G((int) cecVar.C, "StarsGiftSentPopupInfo", mhc.l(this.Q1))), pf6.M0(2131743190, null), new q37((byte) 5, j));
                    L.j = 5000;
                    L.k(true);
                    if (v56Var != null) {
                        v56Var.c(true);
                    }
                    c3b.v(this.a, false).Q(true);
                } else if (str != null) {
                    b41.b0(S).Q(2131624012, 36, pf6.a0(null, null, 2131743519, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lfc lfcVar;
        if ((i == es7.x3 || i == es7.z3) && (lfcVar = this.S1) != null) {
            lfcVar.O(true);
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
