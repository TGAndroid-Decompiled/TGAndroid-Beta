package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d6b extends mz0 implements nt7 {
    public final hi2 O1;
    public final FrameLayout P1;
    public final TLRPC.User Q1;
    public final Runnable R1;
    public ahc S1;
    public boolean T1;

    public d6b(Context context, hvb hvbVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, hvbVar);
        this.Q1 = user;
        this.R1 = runnable;
        this.q1 = 0.2f;
        rt7.f(this.a).b(this, rt7.z3);
        rt7.f(this.a).b(this, rt7.B3);
        F();
        td9 td9Var = this.j1;
        int i = this.s0;
        td9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new la9(this, (byte) 12));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        p0(lvb.i5);
        hi2 hi2Var = new hi2(context, hvbVar, (byte) 6);
        this.O1 = hi2Var;
        ((TextView) hi2Var.c).setText(ag6.M0(2131749370, null));
        ya6 ya6Var = (ya6) hi2Var.d;
        ya6Var.setText(TextUtils.concat(pl.U2(ag6.a0(null, null, 2131749372, bjc.l(user))), " ", pl.F2(pl.R2(ag6.M0(2131749371, null).replace(' ', (char) 160), new Runnable(this) {
            public final d6b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                d6b d6bVar = this.b;
                switch (b) {
                    case 0:
                        bya byaVar = new bya(d6bVar.getContext());
                        if (!pl.Q1() && !pl.u1(d6bVar.f1) && (eVar = d6bVar.f1) != null) {
                            byaVar.U(eVar);
                        }
                        byaVar.show();
                        return;
                    default:
                        l11.u(d6bVar.getContext(), ag6.M0(2131744564, null));
                        return;
                }
            }
        }), true)));
        ya6Var.setMaxWidth(ok5.a(ya6Var.getText(), ya6Var.getPaint()) + 1);
        this.k1.setTitle(E0());
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.q(user);
        ((bf0) hi2Var.b).g(user, pc0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        ya6 ya6Var2 = new ya6(context, hvbVar);
        frameLayout.setPadding(0, pl.M(11.0f), 0, pl.M(11.0f));
        ya6Var2.setTextSize(1, 12.0f);
        jwb.X(ya6Var2, lvb.B6, hvbVar);
        jwb.G(ya6Var2, lvb.Xc, hvbVar);
        ya6Var2.setText(pl.P2(ag6.M0(2131744565, null), -1, 0, new Runnable(this) {
            public final d6b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                d6b d6bVar = this.b;
                switch (b) {
                    case 0:
                        bya byaVar = new bya(d6bVar.getContext());
                        if (!pl.Q1() && !pl.u1(d6bVar.f1) && (eVar = d6bVar.f1) != null) {
                            byaVar.U(eVar);
                        }
                        byaVar.show();
                        return;
                    default:
                        l11.u(d6bVar.getContext(), ag6.M0(2131744564, null));
                        return;
                }
            }
        }, null));
        ya6Var2.setGravity(17);
        ya6Var2.setMaxWidth(ok5.a(ya6Var2.getText(), ya6Var2.getPaint()));
        frameLayout.addView(ya6Var2, j0f.e(-2, -1, 17));
        jwb.h(lvb.h5, hvbVar, frameLayout);
        this.b.addView(new vm4(getContext()), j0f.c(-1.0f, -1));
        ahc ahcVar = this.S1;
        if (ahcVar != null) {
            ahcVar.O(false);
        }
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.a, 0, true, new zo8(this, (byte) 27), this.H0);
        this.S1 = ahcVar;
        return ahcVar;
    }

    @Override
    public final void E() {
        super.E();
        rt7.f(this.a).n(this, rt7.z3);
        rt7.f(this.a).n(this, rt7.B3);
    }

    @Override
    public final CharSequence E0() {
        hi2 hi2Var = this.O1;
        if (hi2Var == null) {
            return null;
        }
        return ((TextView) hi2Var.c).getText();
    }

    public final void T0(rfc rfcVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            f66 f66Var = LaunchActivity.H1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    u31 L = c41.b0(S).L(2131624222, ag6.M0(2131744698, null), pl.U2(ag6.G((int) rfcVar.C, "StarsGiftSentPopupInfo", bjc.l(this.Q1))), ag6.M0(2131743145, null), new b47((byte) 5, j));
                    L.j = 5000;
                    L.k(true);
                    if (f66Var != null) {
                        f66Var.c(true);
                    }
                    o4b.v(this.a, false).Q(true);
                } else if (str != null) {
                    c41.b0(S).Q(2131624012, 36, ag6.a0(null, null, 2131743474, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ahc ahcVar;
        if ((i == rt7.z3 || i == rt7.B3) && (ahcVar = this.S1) != null) {
            ahcVar.O(true);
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
