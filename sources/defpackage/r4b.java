package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r4b extends mz0 implements as7 {
    public final ii2 O1;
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
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        this.j1.setItemAnimator(zd3Var);
        p0(wtb.i5);
        ii2 ii2Var = new ii2(context, stbVar, (byte) 6);
        this.O1 = ii2Var;
        ((TextView) ii2Var.c).setText(qf6.M0(2131749370, null));
        oa6 oa6Var = (oa6) ii2Var.d;
        oa6Var.setText(TextUtils.concat(pl.U2(qf6.a0(null, null, 2131749372, mhc.l(user))), " ", pl.F2(pl.R2(qf6.M0(2131749371, null).replace(' ', (char) 160), new Runnable(this) {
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
                        if (!pl.Q1() && !pl.u1(r4bVar.f1) && (eVar = r4bVar.f1) != null) {
                            owaVar.U(eVar);
                        }
                        owaVar.show();
                        return;
                    default:
                        l11.u(r4bVar.getContext(), qf6.M0(2131744607, null));
                        return;
                }
            }
        }), true)));
        oa6Var.setMaxWidth(gk5.a(oa6Var.getText(), oa6Var.getPaint()) + 1);
        this.k1.setTitle(E0());
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.q(user);
        ((bf0) ii2Var.b).g(user, pc0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        oa6 oa6Var2 = new oa6(context, stbVar);
        frameLayout.setPadding(0, pl.M(11.0f), 0, pl.M(11.0f));
        oa6Var2.setTextSize(1, 12.0f);
        uub.X(oa6Var2, wtb.B6, stbVar);
        uub.G(oa6Var2, wtb.Xc, stbVar);
        oa6Var2.setText(pl.P2(qf6.M0(2131744608, null), -1, 0, new Runnable(this) {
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
                        if (!pl.Q1() && !pl.u1(r4bVar.f1) && (eVar = r4bVar.f1) != null) {
                            owaVar.U(eVar);
                        }
                        owaVar.show();
                        return;
                    default:
                        l11.u(r4bVar.getContext(), qf6.M0(2131744607, null));
                        return;
                }
            }
        }, null));
        oa6Var2.setGravity(17);
        oa6Var2.setMaxWidth(gk5.a(oa6Var2.getText(), oa6Var2.getPaint()));
        frameLayout.addView(oa6Var2, sye.e(-2, -1, 17));
        uub.h(wtb.h5, stbVar, frameLayout);
        this.b.addView(new mm4(getContext()), sye.c(-1.0f, -1));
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
        ii2 ii2Var = this.O1;
        if (ii2Var == null) {
            return null;
        }
        return ((TextView) ii2Var.c).getText();
    }

    public final void T0(cec cecVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            w56 w56Var = LaunchActivity.H1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    u31 L = c41.b0(S).L(2131624222, qf6.M0(2131744741, null), pl.U2(qf6.G((int) cecVar.C, "StarsGiftSentPopupInfo", mhc.l(this.Q1))), qf6.M0(2131743188, null), new r37((byte) 5, j));
                    L.j = 5000;
                    L.k(true);
                    if (w56Var != null) {
                        w56Var.c(true);
                    }
                    c3b.v(this.a, false).Q(true);
                } else if (str != null) {
                    c41.b0(S).Q(2131624012, 36, qf6.a0(null, null, 2131743517, str)).j();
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
        os1 os1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof cw1) {
            cw1 cw1Var = (cw1) Q;
            if (cw1Var.X7() && (os1Var = cw1Var.a0) != null) {
                os1Var.V();
            }
        }
        super.show();
    }
}
