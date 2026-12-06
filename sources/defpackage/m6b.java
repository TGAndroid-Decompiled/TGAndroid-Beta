package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class m6b extends rz0 implements ut7 {
    public final mi2 O1;
    public final FrameLayout P1;
    public final TLRPC.User Q1;
    public final Runnable R1;
    public hhc S1;
    public boolean T1;

    public m6b(Context context, nvb nvbVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, nvbVar);
        this.Q1 = user;
        this.R1 = runnable;
        this.q1 = 0.2f;
        yt7.f(this.a).b(this, yt7.z3);
        yt7.f(this.a).b(this, yt7.B3);
        F();
        ce9 ce9Var = this.j1;
        int i = this.s0;
        ce9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new ua9(this, (byte) 12));
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.j1.setItemAnimator(ee3Var);
        p0(svb.i5);
        mi2 mi2Var = new mi2(context, nvbVar, (byte) 6);
        this.O1 = mi2Var;
        ((TextView) mi2Var.c).setText(fg6.M0(2131749371, null));
        db6 db6Var = (db6) mi2Var.d;
        db6Var.setText(TextUtils.concat(ul.U2(fg6.a0(null, null, 2131749373, ijc.l(user))), " ", ul.F2(ul.R2(fg6.M0(2131749372, null).replace(' ', (char) 160), new Runnable(this) {
            public final m6b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                m6b m6bVar = this.b;
                switch (b) {
                    case 0:
                        kya kyaVar = new kya(m6bVar.getContext());
                        if (!ul.Q1() && !ul.u1(m6bVar.f1) && (eVar = m6bVar.f1) != null) {
                            kyaVar.U(eVar);
                        }
                        kyaVar.show();
                        return;
                    default:
                        q11.u(m6bVar.getContext(), fg6.M0(2131744565, null));
                        return;
                }
            }
        }), true)));
        db6Var.setMaxWidth(uk5.a(db6Var.getText(), db6Var.getPaint()) + 1);
        this.k1.setTitle(E0());
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.q(user);
        ((gf0) mi2Var.b).g(user, uc0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        db6 db6Var2 = new db6(context, nvbVar);
        frameLayout.setPadding(0, ul.M(11.0f), 0, ul.M(11.0f));
        db6Var2.setTextSize(1, 12.0f);
        qwb.X(db6Var2, svb.B6, nvbVar);
        qwb.G(db6Var2, svb.Xc, nvbVar);
        db6Var2.setText(ul.P2(fg6.M0(2131744566, null), -1, 0, new Runnable(this) {
            public final m6b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                m6b m6bVar = this.b;
                switch (b) {
                    case 0:
                        kya kyaVar = new kya(m6bVar.getContext());
                        if (!ul.Q1() && !ul.u1(m6bVar.f1) && (eVar = m6bVar.f1) != null) {
                            kyaVar.U(eVar);
                        }
                        kyaVar.show();
                        return;
                    default:
                        q11.u(m6bVar.getContext(), fg6.M0(2131744565, null));
                        return;
                }
            }
        }, null));
        db6Var2.setGravity(17);
        db6Var2.setMaxWidth(uk5.a(db6Var2.getText(), db6Var2.getPaint()));
        frameLayout.addView(db6Var2, n0f.e(-2, -1, 17));
        qwb.h(svb.h5, nvbVar, frameLayout);
        this.b.addView(new xm4(getContext()), n0f.c(-1.0f, -1));
        hhc hhcVar = this.S1;
        if (hhcVar != null) {
            hhcVar.O(false);
        }
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.a, 0, true, new hp8(this, (byte) 27), this.H0);
        this.S1 = hhcVar;
        return hhcVar;
    }

    @Override
    public final void E() {
        super.E();
        yt7.f(this.a).n(this, yt7.z3);
        yt7.f(this.a).n(this, yt7.B3);
    }

    @Override
    public final CharSequence E0() {
        mi2 mi2Var = this.O1;
        if (mi2Var == null) {
            return null;
        }
        return ((TextView) mi2Var.c).getText();
    }

    public final void T0(yfc yfcVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            k66 k66Var = LaunchActivity.H1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    z31 L = h41.b0(S).L(2131624223, fg6.M0(2131744699, null), ul.U2(fg6.G((int) yfcVar.C, "StarsGiftSentPopupInfo", ijc.l(this.Q1))), fg6.M0(2131743146, null), new h47((byte) 4, j));
                    L.j = 5000;
                    L.k(true);
                    if (k66Var != null) {
                        k66Var.c(true);
                    }
                    x4b.v(this.a, false).Q(true);
                } else if (str != null) {
                    h41.b0(S).Q(2131624012, 36, fg6.a0(null, null, 2131743475, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hhc hhcVar;
        if ((i == yt7.z3 || i == yt7.B3) && (hhcVar = this.S1) != null) {
            hhcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ts1 ts1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            gw1 gw1Var = (gw1) Q;
            if (gw1Var.X7() && (ts1Var = gw1Var.a0) != null) {
                ts1Var.V();
            }
        }
        super.show();
    }
}
