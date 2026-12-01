package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class u3b extends zy0 implements gr7 {
    public final uh2 O1;
    public final FrameLayout P1;
    public final TLRPC.User Q1;
    public final Runnable R1;
    public lec S1;
    public boolean T1;

    public u3b(Context context, vsb vsbVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, vsbVar);
        this.Q1 = user;
        this.R1 = runnable;
        this.q1 = 0.2f;
        kr7.f(this.a).b(this, kr7.x3);
        kr7.f(this.a).b(this, kr7.z3);
        G();
        qb9 qb9Var = this.j1;
        int i = this.s0;
        qb9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new h89(this, (byte) 12));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        p0(zsb.i5);
        uh2 uh2Var = new uh2(context, vsbVar, (byte) 6);
        this.O1 = uh2Var;
        ((TextView) uh2Var.c).setText(ue6.M0(2131749370, null));
        t96 t96Var = (t96) uh2Var.d;
        t96Var.setText(TextUtils.concat(gl.T2(ue6.a0(null, null, 2131749372, lgc.l(user))), " ", gl.E2(gl.Q2(ue6.M0(2131749371, null).replace(' ', (char) 160), new Runnable(this) {
            public final u3b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                u3b u3bVar = this.b;
                switch (b) {
                    case 0:
                        rva rvaVar = new rva(u3bVar.getContext());
                        if (!gl.P1() && !gl.t1(u3bVar.f1) && (eVar = u3bVar.f1) != null) {
                            rvaVar.U(eVar);
                        }
                        rvaVar.show();
                        return;
                    default:
                        y01.u(u3bVar.getContext(), ue6.M0(2131744615, null));
                        return;
                }
            }
        }), true)));
        t96Var.setMaxWidth(kj5.a(t96Var.getText(), t96Var.getPaint()) + 1);
        this.k1.setTitle(E0());
        bc0 bc0Var = new bc0((vsb) null);
        bc0Var.q(user);
        ((ne0) uh2Var.b).g(user, bc0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        t96 t96Var2 = new t96(context, vsbVar);
        frameLayout.setPadding(0, gl.M(11.0f), 0, gl.M(11.0f));
        t96Var2.setTextSize(1, 12.0f);
        xtb.X(t96Var2, zsb.B6, vsbVar);
        xtb.G(t96Var2, zsb.Xc, vsbVar);
        t96Var2.setText(gl.O2(ue6.M0(2131744616, null), -1, 0, new Runnable(this) {
            public final u3b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                u3b u3bVar = this.b;
                switch (b) {
                    case 0:
                        rva rvaVar = new rva(u3bVar.getContext());
                        if (!gl.P1() && !gl.t1(u3bVar.f1) && (eVar = u3bVar.f1) != null) {
                            rvaVar.U(eVar);
                        }
                        rvaVar.show();
                        return;
                    default:
                        y01.u(u3bVar.getContext(), ue6.M0(2131744615, null));
                        return;
                }
            }
        }, null));
        t96Var2.setGravity(17);
        t96Var2.setMaxWidth(kj5.a(t96Var2.getText(), t96Var2.getPaint()));
        frameLayout.addView(t96Var2, rxe.e(-2, -1, 17));
        xtb.h(zsb.h5, vsbVar, frameLayout);
        this.b.addView(new rl4(getContext()), rxe.c(-1.0f, -1));
        lec lecVar = this.S1;
        if (lecVar != null) {
            lecVar.O(false);
        }
    }

    @Override
    public final pb9 B0(qb9 qb9Var) {
        lec lecVar = new lec(this.j1, getContext(), this.a, 0, true, new ym8(this, (byte) 26), this.H0);
        this.S1 = lecVar;
        return lecVar;
    }

    @Override
    public final CharSequence E0() {
        uh2 uh2Var = this.O1;
        if (uh2Var == null) {
            return null;
        }
        return ((TextView) uh2Var.c).getText();
    }

    @Override
    public final void F() {
        super.F();
        kr7.f(this.a).n(this, kr7.x3);
        kr7.f(this.a).n(this, kr7.z3);
    }

    public final void T0(cdc cdcVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            a56 a56Var = LaunchActivity.H1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    h31 L = p31.b0(S).L(2131624222, ue6.M0(2131744749, null), gl.T2(ue6.G((int) cdcVar.C, "StarsGiftSentPopupInfo", lgc.l(this.Q1))), ue6.M0(2131743196, null), new w27((byte) 5, j));
                    L.j = 5000;
                    L.k(true);
                    if (a56Var != null) {
                        a56Var.c(true);
                    }
                    f2b.v(this.a, false).Q(true);
                } else if (str != null) {
                    p31.b0(S).Q(2131624012, 36, ue6.a0(null, null, 2131743525, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lec lecVar;
        if ((i == kr7.x3 || i == kr7.z3) && (lecVar = this.S1) != null) {
            lecVar.O(true);
        }
    }

    @Override
    public final void show() {
        as1 as1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof ov1) {
            ov1 ov1Var = (ov1) Q;
            if (ov1Var.W7() && (as1Var = ov1Var.a0) != null) {
                as1Var.V();
            }
        }
        super.show();
    }
}
