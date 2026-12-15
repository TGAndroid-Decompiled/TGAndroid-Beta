package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class t8b extends wz0 implements nv7 {
    public final cj2 O1;
    public final FrameLayout P1;
    public final TLRPC.User Q1;
    public final Runnable R1;
    public rjc S1;
    public boolean T1;

    public t8b(Context context, yxb yxbVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, yxbVar);
        this.Q1 = user;
        this.R1 = runnable;
        this.q1 = 0.2f;
        rv7.f(this.a).b(this, rv7.z3);
        rv7.f(this.a).b(this, rv7.B3);
        G();
        dg9 dg9Var = this.j1;
        int i = this.s0;
        dg9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new gc9(this, (byte) 13));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        p0(cyb.c5);
        cj2 cj2Var = new cj2(context, yxbVar, (byte) 6);
        this.O1 = cj2Var;
        ((TextView) cj2Var.c).setText(hi6.M0(2131749345, null));
        fd6 fd6Var = (fd6) cj2Var.d;
        fd6Var.setText(TextUtils.concat(bm.V2(hi6.a0(null, null, 2131749347, rlc.l(user))), " ", bm.G2(bm.S2(hi6.M0(2131749346, null).replace(' ', (char) 160), new Runnable(this) {
            public final t8b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                t8b t8bVar = this.b;
                switch (b) {
                    case 0:
                        n0b n0bVar = new n0b(t8bVar.getContext());
                        if (!bm.R1() && !bm.v1(t8bVar.f1) && (eVar = t8bVar.f1) != null) {
                            n0bVar.U(eVar);
                        }
                        n0bVar.show();
                        return;
                    default:
                        v11.u(t8bVar.getContext(), hi6.M0(2131744526, null));
                        return;
                }
            }
        }), true)));
        fd6Var.setMaxWidth(um5.a(fd6Var.getText(), fd6Var.getPaint()) + 1);
        this.k1.setTitle(E0());
        ad0 ad0Var = new ad0((yxb) null);
        ad0Var.q(user);
        ((mf0) cj2Var.b).g(user, ad0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        fd6 fd6Var2 = new fd6(context, yxbVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        fd6Var2.setTextSize(1, 12.0f);
        ezb.X(fd6Var2, cyb.v6, yxbVar);
        ezb.G(fd6Var2, cyb.Rc, yxbVar);
        fd6Var2.setText(bm.Q2(hi6.M0(2131744527, null), -1, 0, new Runnable(this) {
            public final t8b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                t8b t8bVar = this.b;
                switch (b) {
                    case 0:
                        n0b n0bVar = new n0b(t8bVar.getContext());
                        if (!bm.R1() && !bm.v1(t8bVar.f1) && (eVar = t8bVar.f1) != null) {
                            n0bVar.U(eVar);
                        }
                        n0bVar.show();
                        return;
                    default:
                        v11.u(t8bVar.getContext(), hi6.M0(2131744526, null));
                        return;
                }
            }
        }, null));
        fd6Var2.setGravity(17);
        fd6Var2.setMaxWidth(um5.a(fd6Var2.getText(), fd6Var2.getPaint()));
        frameLayout.addView(fd6Var2, h3f.e(-2, -1, 17));
        ezb.h(cyb.b5, yxbVar, frameLayout);
        this.b.addView(new qn4(getContext()), h3f.c(-1.0f, -1));
        rjc rjcVar = this.S1;
        if (rjcVar != null) {
            rjcVar.O(false);
        }
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(this.j1, getContext(), this.a, 0, true, new fr8(this, (byte) 27), this.H0);
        this.S1 = rjcVar;
        return rjcVar;
    }

    @Override
    public final CharSequence E0() {
        cj2 cj2Var = this.O1;
        if (cj2Var == null) {
            return null;
        }
        return ((TextView) cj2Var.c).getText();
    }

    @Override
    public final void F() {
        super.F();
        rv7.f(this.a).n(this, rv7.z3);
        rv7.f(this.a).n(this, rv7.B3);
    }

    public final void T0(gic gicVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            n86 n86Var = LaunchActivity.I1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    e41 L = m41.b0(S).L(2131624223, hi6.M0(2131744660, null), bm.V2(hi6.G((int) gicVar.C, "StarsGiftSentPopupInfo", rlc.l(this.Q1))), hi6.M0(2131743107, null), new x57((byte) 4, j));
                    L.j = 5000;
                    L.k(true);
                    if (n86Var != null) {
                        n86Var.c(true);
                    }
                    d7b.v(this.a, false).Q(true);
                } else if (str != null) {
                    m41.b0(S).Q(2131624012, 36, hi6.a0(null, null, 2131743436, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rjc rjcVar;
        if ((i == rv7.z3 || i == rv7.B3) && (rjcVar = this.S1) != null) {
            rjcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ws1 ws1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            gw1 gw1Var = (gw1) Q;
            if (gw1Var.U7() && (ws1Var = gw1Var.a0) != null) {
                ws1Var.V();
            }
        }
        super.show();
    }
}
