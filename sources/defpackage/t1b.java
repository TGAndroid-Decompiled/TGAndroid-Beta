package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class t1b extends nz0 implements kp7 {
    public final zh2 S1;
    public final FrameLayout T1;
    public final TLRPC.User U1;
    public final Runnable V1;
    public ncc W1;
    public boolean X1;

    public t1b(Context context, wqb wqbVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, wqbVar);
        this.U1 = user;
        this.V1 = runnable;
        this.u1 = 0.2f;
        op7.f(this.a).b(this, op7.x3);
        op7.f(this.a).b(this, op7.z3);
        J();
        u99 u99Var = this.n1;
        int i = this.u0;
        u99Var.setPadding(i, 0, i, 0);
        this.n1.setOnItemClickListener(new u59(this, (byte) 13));
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.n1.setItemAnimator(hd3Var);
        u0(brb.i5);
        zh2 zh2Var = new zh2(context, wqbVar, (byte) 6);
        this.S1 = zh2Var;
        ((TextView) zh2Var.c).setText(nd6.M0(2131749346, null));
        n86 n86Var = (n86) zh2Var.d;
        n86Var.setText(TextUtils.concat(hm.S2(nd6.a0(null, null, 2131749348, nec.l(user))), " ", hm.D2(hm.P2(nd6.M0(2131749347, null).replace(' ', (char) 160), new Runnable(this) {
            public final t1b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                t1b t1bVar = this.b;
                switch (b) {
                    case 0:
                        rta rtaVar = new rta(t1bVar.getContext());
                        if (!hm.O1() && !hm.s1(t1bVar.i1) && (eVar = t1bVar.i1) != null) {
                            rtaVar.Y(eVar);
                        }
                        rtaVar.show();
                        return;
                    default:
                        m11.u(t1bVar.getContext(), nd6.M0(2131744591, null));
                        return;
                }
            }
        }), true)));
        n86Var.setMaxWidth(ei5.a(n86Var.getText(), n86Var.getPaint()) + 1);
        this.o1.setTitle(K0());
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.q(user);
        ((df0) zh2Var.b).g(user, rc0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        n86 n86Var2 = new n86(context, wqbVar);
        frameLayout.setPadding(0, hm.L(11.0f), 0, hm.L(11.0f));
        n86Var2.setTextSize(1, 12.0f);
        asb.X(n86Var2, brb.B6, wqbVar);
        asb.G(n86Var2, brb.Xc, wqbVar);
        n86Var2.setText(hm.N2(nd6.M0(2131744592, null), -1, 0, new Runnable(this) {
            public final t1b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                t1b t1bVar = this.b;
                switch (b) {
                    case 0:
                        rta rtaVar = new rta(t1bVar.getContext());
                        if (!hm.O1() && !hm.s1(t1bVar.i1) && (eVar = t1bVar.i1) != null) {
                            rtaVar.Y(eVar);
                        }
                        rtaVar.show();
                        return;
                    default:
                        m11.u(t1bVar.getContext(), nd6.M0(2131744591, null));
                        return;
                }
            }
        }, null));
        n86Var2.setGravity(17);
        n86Var2.setMaxWidth(ei5.a(n86Var2.getText(), n86Var2.getPaint()));
        frameLayout.addView(n86Var2, dve.e(-2, -1, 17));
        asb.h(brb.h5, wqbVar, frameLayout);
        this.b.addView(new xk4(getContext()), dve.c(-1.0f, -1));
        ncc nccVar = this.W1;
        if (nccVar != null) {
            nccVar.O(false);
        }
    }

    @Override
    public final void H() {
        super.H();
        op7.f(this.a).n(this, op7.x3);
        op7.f(this.a).n(this, op7.z3);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.a, 0, true, new tl8(this, (byte) 25), this.J0);
        this.W1 = nccVar;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        zh2 zh2Var = this.S1;
        if (zh2Var == null) {
            return null;
        }
        return ((TextView) zh2Var.c).getText();
    }

    public final void Z0(ebc ebcVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.V1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            v36 v36Var = LaunchActivity.H1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    v31 L = d41.b0(S).L(2131624220, nd6.M0(2131744725, null), hm.S2(nd6.G((int) ebcVar.C, "StarsGiftSentPopupInfo", nec.l(this.U1))), nd6.M0(2131743172, null), new q17((byte) 5, j));
                    L.j = 5000;
                    L.k(true);
                    if (v36Var != null) {
                        v36Var.c(true);
                    }
                    e0b.v(this.a, false).Q(true);
                } else if (str != null) {
                    d41.b0(S).Q(2131624012, 36, nd6.a0(null, null, 2131743501, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ncc nccVar;
        if ((i == op7.x3 || i == op7.z3) && (nccVar = this.W1) != null) {
            nccVar.O(true);
        }
    }

    @Override
    public final void show() {
        ns1 ns1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof zv1) {
            zv1 zv1Var = (zv1) Q;
            if (zv1Var.Y7() && (ns1Var = zv1Var.a0) != null) {
                ns1Var.U();
            }
        }
        super.show();
    }
}
