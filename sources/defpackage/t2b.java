package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class t2b extends oy0 implements hq7 {
    public final bh2 S1;
    public final FrameLayout T1;
    public final TLRPC.User U1;
    public final Runnable V1;
    public jdc W1;
    public boolean X1;

    public t2b(Context context, trb trbVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, trbVar);
        this.U1 = user;
        this.V1 = runnable;
        this.u1 = 0.2f;
        lq7.f(this.a).b(this, lq7.x3);
        lq7.f(this.a).b(this, lq7.z3);
        J();
        ra9 ra9Var = this.n1;
        int i = this.u0;
        ra9Var.setPadding(i, 0, i, 0);
        this.n1.setOnItemClickListener(new h79(this, (byte) 12));
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.n1.setItemAnimator(lc3Var);
        u0(xrb.i5);
        bh2 bh2Var = new bh2(context, trbVar, (byte) 6);
        this.S1 = bh2Var;
        ((TextView) bh2Var.c).setText(xd6.M0(2131749370, null));
        v86 v86Var = (v86) bh2Var.d;
        v86Var.setText(TextUtils.concat(hl.T2(xd6.a0(null, null, 2131749372, jfc.l(user))), " ", hl.E2(hl.Q2(xd6.M0(2131749371, null).replace(' ', (char) 160), new Runnable(this) {
            public final t2b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                t2b t2bVar = this.b;
                switch (b) {
                    case 0:
                        qua quaVar = new qua(t2bVar.getContext());
                        if (!hl.P1() && !hl.t1(t2bVar.i1) && (eVar = t2bVar.i1) != null) {
                            quaVar.Y(eVar);
                        }
                        quaVar.show();
                        return;
                    default:
                        n01.u(t2bVar.getContext(), xd6.M0(2131744615, null));
                        return;
                }
            }
        }), true)));
        v86Var.setMaxWidth(ni5.a(v86Var.getText(), v86Var.getPaint()) + 1);
        this.o1.setTitle(K0());
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.q(user);
        ((de0) bh2Var.b).g(user, rb0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        v86 v86Var2 = new v86(context, trbVar);
        frameLayout.setPadding(0, hl.M(11.0f), 0, hl.M(11.0f));
        v86Var2.setTextSize(1, 12.0f);
        vsb.X(v86Var2, xrb.B6, trbVar);
        vsb.G(v86Var2, xrb.Xc, trbVar);
        v86Var2.setText(hl.O2(xd6.M0(2131744616, null), -1, 0, new Runnable(this) {
            public final t2b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                t2b t2bVar = this.b;
                switch (b) {
                    case 0:
                        qua quaVar = new qua(t2bVar.getContext());
                        if (!hl.P1() && !hl.t1(t2bVar.i1) && (eVar = t2bVar.i1) != null) {
                            quaVar.Y(eVar);
                        }
                        quaVar.show();
                        return;
                    default:
                        n01.u(t2bVar.getContext(), xd6.M0(2131744615, null));
                        return;
                }
            }
        }, null));
        v86Var2.setGravity(17);
        v86Var2.setMaxWidth(ni5.a(v86Var2.getText(), v86Var2.getPaint()));
        frameLayout.addView(v86Var2, rwe.e(-2, -1, 17));
        vsb.h(xrb.h5, trbVar, frameLayout);
        this.b.addView(new uk4(getContext()), rwe.c(-1.0f, -1));
        jdc jdcVar = this.W1;
        if (jdcVar != null) {
            jdcVar.O(false);
        }
    }

    @Override
    public final void H() {
        super.H();
        lq7.f(this.a).n(this, lq7.x3);
        lq7.f(this.a).n(this, lq7.z3);
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(this.n1, getContext(), this.a, 0, true, new wl8(this, (byte) 26), this.J0);
        this.W1 = jdcVar;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        bh2 bh2Var = this.S1;
        if (bh2Var == null) {
            return null;
        }
        return ((TextView) bh2Var.c).getText();
    }

    public final void Z0(acc accVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.V1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            d46 d46Var = LaunchActivity.H1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    w21 L = e31.b0(S).L(2131624222, xd6.M0(2131744749, null), hl.T2(xd6.G((int) accVar.C, "StarsGiftSentPopupInfo", jfc.l(this.U1))), xd6.M0(2131743196, null), new y17((byte) 5, j));
                    L.j = 5000;
                    L.k(true);
                    if (d46Var != null) {
                        d46Var.c(true);
                    }
                    e1b.v(this.a, false).Q(true);
                } else if (str != null) {
                    e31.b0(S).Q(2131624012, 36, xd6.a0(null, null, 2131743525, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jdc jdcVar;
        if ((i == lq7.x3 || i == lq7.z3) && (jdcVar = this.W1) != null) {
            jdcVar.O(true);
        }
    }

    @Override
    public final void show() {
        pr1 pr1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof cv1) {
            cv1 cv1Var = (cv1) Q;
            if (cv1Var.W7() && (pr1Var = cv1Var.a0) != null) {
                pr1Var.U();
            }
        }
        super.show();
    }
}
