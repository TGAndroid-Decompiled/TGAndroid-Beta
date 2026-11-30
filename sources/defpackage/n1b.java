package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class n1b extends oy0 implements ap7 {
    public final ah2 S1;
    public final FrameLayout T1;
    public final TLRPC.User U1;
    public final Runnable V1;
    public ccc W1;
    public boolean X1;

    public n1b(Context context, kqb kqbVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, kqbVar);
        this.U1 = user;
        this.V1 = runnable;
        this.u1 = 0.2f;
        ep7.f(this.a).b(this, ep7.y3);
        ep7.f(this.a).b(this, ep7.A3);
        J();
        l99 l99Var = this.n1;
        int i = this.u0;
        l99Var.setPadding(i, 0, i, 0);
        this.n1.setOnItemClickListener(new b69(this, (byte) 12));
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.n1.setItemAnimator(ic3Var);
        t0(pqb.i5);
        ah2 ah2Var = new ah2(context, kqbVar, (byte) 6);
        this.S1 = ah2Var;
        ((TextView) ah2Var.c).setText(sc6.M0(2131749370, null));
        s76 s76Var = (s76) ah2Var.d;
        s76Var.setText(TextUtils.concat(gl.T2(sc6.a0(null, null, 2131749372, cec.l(user))), " ", gl.E2(gl.Q2(sc6.M0(2131749371, null).replace(' ', (char) 160), new Runnable(this) {
            public final n1b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                n1b n1bVar = this.b;
                switch (b) {
                    case 0:
                        ita itaVar = new ita(n1bVar.getContext());
                        if (!gl.P1() && !gl.t1(n1bVar.i1) && (eVar = n1bVar.i1) != null) {
                            itaVar.X(eVar);
                        }
                        itaVar.show();
                        return;
                    default:
                        n01.u(n1bVar.getContext(), sc6.M0(2131744615, null));
                        return;
                }
            }
        }), true)));
        s76Var.setMaxWidth(jh5.a(s76Var.getText(), s76Var.getPaint()) + 1);
        this.o1.setTitle(K0());
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.q(user);
        ((de0) ah2Var.b).g(user, rb0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        s76 s76Var2 = new s76(context, kqbVar);
        frameLayout.setPadding(0, gl.M(11.0f), 0, gl.M(11.0f));
        s76Var2.setTextSize(1, 12.0f);
        nrb.X(s76Var2, pqb.B6, kqbVar);
        nrb.G(s76Var2, pqb.Xc, kqbVar);
        s76Var2.setText(gl.O2(sc6.M0(2131744616, null), -1, 0, new Runnable(this) {
            public final n1b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                n1b n1bVar = this.b;
                switch (b) {
                    case 0:
                        ita itaVar = new ita(n1bVar.getContext());
                        if (!gl.P1() && !gl.t1(n1bVar.i1) && (eVar = n1bVar.i1) != null) {
                            itaVar.X(eVar);
                        }
                        itaVar.show();
                        return;
                    default:
                        n01.u(n1bVar.getContext(), sc6.M0(2131744615, null));
                        return;
                }
            }
        }, null));
        s76Var2.setGravity(17);
        s76Var2.setMaxWidth(jh5.a(s76Var2.getText(), s76Var2.getPaint()));
        frameLayout.addView(s76Var2, que.e(-2, -1, 17));
        nrb.h(pqb.h5, kqbVar, frameLayout);
        this.b.addView(new pk4(getContext()), que.c(-1.0f, -1));
        ccc cccVar = this.W1;
        if (cccVar != null) {
            cccVar.O(false);
        }
    }

    @Override
    public final void H() {
        super.H();
        ep7.f(this.a).n(this, ep7.y3);
        ep7.f(this.a).n(this, ep7.A3);
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(this.n1, getContext(), this.a, 0, true, new jl8(this, (byte) 25), this.J0);
        this.W1 = cccVar;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        ah2 ah2Var = this.S1;
        if (ah2Var == null) {
            return null;
        }
        return ((TextView) ah2Var.c).getText();
    }

    public final void Z0(tac tacVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.V1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            a36 a36Var = LaunchActivity.H1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    w21 L = e31.b0(S).L(2131624222, sc6.M0(2131744749, null), gl.T2(sc6.G((int) tacVar.C, "StarsGiftSentPopupInfo", cec.l(this.U1))), sc6.M0(2131743196, null), new x07((byte) 5, j));
                    L.j = 5000;
                    L.k(true);
                    if (a36Var != null) {
                        a36Var.c(true);
                    }
                    wza.v(this.a, false).Q(true);
                } else if (str != null) {
                    e31.b0(S).Q(2131624012, 36, sc6.a0(null, null, 2131743525, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ccc cccVar;
        if ((i == ep7.y3 || i == ep7.A3) && (cccVar = this.W1) != null) {
            cccVar.O(true);
        }
    }

    @Override
    public final void show() {
        pr1 pr1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof cv1) {
            cv1 cv1Var = (cv1) Q;
            if (cv1Var.X7() && (pr1Var = cv1Var.a0) != null) {
                pr1Var.U();
            }
        }
        super.show();
    }
}
