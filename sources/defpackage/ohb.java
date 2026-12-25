package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ohb extends j11 implements r28 {
    public final gl2 R1;
    public final FrameLayout S1;
    public final TLRPC.User T1;
    public final Runnable U1;
    public jtc V1;
    public boolean W1;

    public ohb(Context context, z6c z6cVar, TLRPC.User user, Runnable runnable) {
        super(context, (e) null, false, false, z6cVar);
        this.T1 = user;
        this.U1 = runnable;
        this.t1 = 0.2f;
        v28.f(this.a).b(this, v28.C3);
        v28.f(this.a).b(this, v28.E3);
        E();
        un9 un9Var = this.m1;
        int i = this.v0;
        un9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new nf9(this, (byte) 14));
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93.h);
        rh3Var.n(350L);
        this.m1.setItemAnimator(rh3Var);
        p0(d7c.c5);
        gl2 gl2Var = new gl2(context, z6cVar, (byte) 6);
        this.R1 = gl2Var;
        ((TextView) gl2Var.c).setText(uo6.M0(2131749278, null));
        tj6 tj6Var = (tj6) gl2Var.d;
        tj6Var.setText(TextUtils.concat(cn.W2(uo6.a0(null, null, 2131749280, lvc.l(user))), " ", cn.H2(cn.T2(uo6.M0(2131749279, null).replace(' ', (char) 160), new Runnable(this) {
            public final ohb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                ohb ohbVar = this.b;
                switch (b) {
                    case 0:
                        g9b g9bVar = new g9b(ohbVar.getContext());
                        if (!cn.S1() && !cn.w1(ohbVar.i1) && (eVar = ohbVar.i1) != null) {
                            g9bVar.U(eVar);
                        }
                        g9bVar.show();
                        return;
                    default:
                        k31.u(ohbVar.getContext(), uo6.M0(2131744419, null));
                        return;
                }
            }
        }), true)));
        tj6Var.setMaxWidth(ss5.a(tj6Var.getText(), tj6Var.getPaint()) + 1);
        this.n1.setTitle(F0());
        le0 le0Var = new le0((z6c) null);
        le0Var.q(user);
        ((yg0) gl2Var.b).g(user, le0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        tj6 tj6Var2 = new tj6(context, z6cVar);
        frameLayout.setPadding(0, cn.M(11.0f), 0, cn.M(11.0f));
        tj6Var2.setTextSize(1, 12.0f);
        f8c.X(tj6Var2, d7c.v6, z6cVar);
        f8c.G(tj6Var2, d7c.Rc, z6cVar);
        tj6Var2.setText(cn.R2(uo6.M0(2131744420, null), -1, 0, new Runnable(this) {
            public final ohb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                ohb ohbVar = this.b;
                switch (b) {
                    case 0:
                        g9b g9bVar = new g9b(ohbVar.getContext());
                        if (!cn.S1() && !cn.w1(ohbVar.i1) && (eVar = ohbVar.i1) != null) {
                            g9bVar.U(eVar);
                        }
                        g9bVar.show();
                        return;
                    default:
                        k31.u(ohbVar.getContext(), uo6.M0(2131744419, null));
                        return;
                }
            }
        }, null));
        tj6Var2.setGravity(17);
        tj6Var2.setMaxWidth(ss5.a(tj6Var2.getText(), tj6Var2.getPaint()));
        frameLayout.addView(tj6Var2, eff.e(-2, -1, 17));
        f8c.h(d7c.b5, z6cVar, frameLayout);
        this.b.addView(new ns4(getContext()), eff.c(-1.0f, -1));
        jtc jtcVar = this.V1;
        if (jtcVar != null) {
            jtcVar.O(false);
        }
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.a, 0, true, new my8(this, (byte) 27), this.K0);
        this.V1 = jtcVar;
        return jtcVar;
    }

    @Override
    public final void D() {
        super.D();
        v28.f(this.a).n(this, v28.C3);
        v28.f(this.a).n(this, v28.E3);
    }

    @Override
    public final CharSequence F0() {
        gl2 gl2Var = this.R1;
        if (gl2Var == null) {
            return null;
        }
        return ((TextView) gl2Var.c).getText();
    }

    public final void U0(yrc yrcVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.U1) != null) {
                runnable.run();
            }
            super.dismiss();
            e T = LaunchActivity.T();
            af6 af6Var = LaunchActivity.N1.z0;
            if (T != null) {
                if (bool.booleanValue()) {
                    u51 L = b61.b0(T).L(2131624237, uo6.M0(2131744553, null), cn.W2(uo6.G((int) yrcVar.C, "StarsGiftSentPopupInfo", lvc.l(this.T1))), uo6.M0(2131742998, null), new oc7((byte) 4, j));
                    L.j = 5000;
                    L.k(true);
                    if (af6Var != null) {
                        af6Var.c(true);
                    }
                    zfb.v(this.a, false).Q(true);
                } else if (str != null) {
                    b61.b0(T).Q(2131624012, 36, uo6.a0(null, null, 2131743327, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jtc jtcVar;
        if ((i == v28.C3 || i == v28.E3) && (jtcVar = this.V1) != null) {
            jtcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ju1 ju1Var;
        e R = LaunchActivity.R();
        if (R instanceof wx1) {
            wx1 wx1Var = (wx1) R;
            if (wx1Var.d8() && (ju1Var = wx1Var.e0) != null) {
                ju1Var.W();
            }
        }
        super.show();
    }
}
