package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class e7b extends wz0 implements nu7 {
    public final qi2 O1;
    public final FrameLayout P1;
    public final TLRPC.User Q1;
    public final Runnable R1;
    public rhc S1;
    public boolean T1;

    public e7b(Context context, ewb ewbVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, ewbVar);
        this.Q1 = user;
        this.R1 = runnable;
        this.q1 = 0.2f;
        ru7.f(this.a).b(this, ru7.z3);
        ru7.f(this.a).b(this, ru7.B3);
        F();
        ye9 ye9Var = this.j1;
        int i = this.s0;
        ye9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new cb9(this, (byte) 13));
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        this.j1.setItemAnimator(he3Var);
        p0(jwb.i5);
        qi2 qi2Var = new qi2(context, ewbVar, (byte) 6);
        this.O1 = qi2Var;
        ((TextView) qi2Var.c).setText(jh6.M0(2131749354, null));
        hc6 hc6Var = (hc6) qi2Var.d;
        hc6Var.setText(TextUtils.concat(am.V2(jh6.a0(null, null, 2131749356, rjc.l(user))), " ", am.G2(am.S2(jh6.M0(2131749355, null).replace(' ', (char) 160), new Runnable(this) {
            public final e7b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                e7b e7bVar = this.b;
                switch (b) {
                    case 0:
                        aza azaVar = new aza(e7bVar.getContext());
                        if (!am.R1() && !am.v1(e7bVar.f1) && (eVar = e7bVar.f1) != null) {
                            azaVar.U(eVar);
                        }
                        azaVar.show();
                        return;
                    default:
                        v11.u(e7bVar.getContext(), jh6.M0(2131744542, null));
                        return;
                }
            }
        }), true)));
        hc6Var.setMaxWidth(xl5.a(hc6Var.getText(), hc6Var.getPaint()) + 1);
        this.k1.setTitle(E0());
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.q(user);
        ((lf0) qi2Var.b).g(user, zc0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        hc6 hc6Var2 = new hc6(context, ewbVar);
        frameLayout.setPadding(0, am.M(11.0f), 0, am.M(11.0f));
        hc6Var2.setTextSize(1, 12.0f);
        hxb.X(hc6Var2, jwb.B6, ewbVar);
        hxb.G(hc6Var2, jwb.Xc, ewbVar);
        hc6Var2.setText(am.Q2(jh6.M0(2131744543, null), -1, 0, new Runnable(this) {
            public final e7b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                e7b e7bVar = this.b;
                switch (b) {
                    case 0:
                        aza azaVar = new aza(e7bVar.getContext());
                        if (!am.R1() && !am.v1(e7bVar.f1) && (eVar = e7bVar.f1) != null) {
                            azaVar.U(eVar);
                        }
                        azaVar.show();
                        return;
                    default:
                        v11.u(e7bVar.getContext(), jh6.M0(2131744542, null));
                        return;
                }
            }
        }, null));
        hc6Var2.setGravity(17);
        hc6Var2.setMaxWidth(xl5.a(hc6Var2.getText(), hc6Var2.getPaint()));
        frameLayout.addView(hc6Var2, b1f.e(-2, -1, 17));
        hxb.h(jwb.h5, ewbVar, frameLayout);
        this.b.addView(new an4(getContext()), b1f.c(-1.0f, -1));
        rhc rhcVar = this.S1;
        if (rhcVar != null) {
            rhcVar.O(false);
        }
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.a, 0, true, new cq8(this, (byte) 27), this.H0);
        this.S1 = rhcVar;
        return rhcVar;
    }

    @Override
    public final void E() {
        super.E();
        ru7.f(this.a).n(this, ru7.z3);
        ru7.f(this.a).n(this, ru7.B3);
    }

    @Override
    public final CharSequence E0() {
        qi2 qi2Var = this.O1;
        if (qi2Var == null) {
            return null;
        }
        return ((TextView) qi2Var.c).getText();
    }

    public final void T0(ggc ggcVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            o76 o76Var = LaunchActivity.I1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    e41 L = m41.b0(S).L(2131624223, jh6.M0(2131744676, null), am.V2(jh6.G((int) ggcVar.C, "StarsGiftSentPopupInfo", rjc.l(this.Q1))), jh6.M0(2131743123, null), new z47((byte) 4, j));
                    L.j = 5000;
                    L.k(true);
                    if (o76Var != null) {
                        o76Var.c(true);
                    }
                    o5b.v(this.a, false).Q(true);
                } else if (str != null) {
                    m41.b0(S).Q(2131624012, 36, jh6.a0(null, null, 2131743452, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rhc rhcVar;
        if ((i == ru7.z3 || i == ru7.B3) && (rhcVar = this.S1) != null) {
            rhcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ws1 ws1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof hw1) {
            hw1 hw1Var = (hw1) Q;
            if (hw1Var.Y7() && (ws1Var = hw1Var.a0) != null) {
                ws1Var.V();
            }
        }
        super.show();
    }
}
