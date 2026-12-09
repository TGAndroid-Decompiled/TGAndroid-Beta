package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class i7b extends wz0 implements zu7 {
    public final qi2 O1;
    public final FrameLayout P1;
    public final TLRPC.User Q1;
    public final Runnable R1;
    public bic S1;
    public boolean T1;

    public i7b(Context context, iwb iwbVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, iwbVar);
        this.Q1 = user;
        this.R1 = runnable;
        this.q1 = 0.2f;
        dv7.f(this.a).b(this, dv7.z3);
        dv7.f(this.a).b(this, dv7.B3);
        G();
        hf9 hf9Var = this.j1;
        int i = this.s0;
        hf9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new lb9(this, (byte) 13));
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.j1.setItemAnimator(je3Var);
        p0(nwb.i5);
        qi2 qi2Var = new qi2(context, iwbVar, (byte) 6);
        this.O1 = qi2Var;
        ((TextView) qi2Var.c).setText(kh6.M0(2131749362, null));
        ic6 ic6Var = (ic6) qi2Var.d;
        ic6Var.setText(TextUtils.concat(bm.V2(kh6.a0(null, null, 2131749364, bkc.l(user))), " ", bm.G2(bm.S2(kh6.M0(2131749363, null).replace(' ', (char) 160), new Runnable(this) {
            public final i7b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                i7b i7bVar = this.b;
                switch (b) {
                    case 0:
                        gza gzaVar = new gza(i7bVar.getContext());
                        if (!bm.R1() && !bm.v1(i7bVar.f1) && (eVar = i7bVar.f1) != null) {
                            gzaVar.U(eVar);
                        }
                        gzaVar.show();
                        return;
                    default:
                        v11.u(i7bVar.getContext(), kh6.M0(2131744556, null));
                        return;
                }
            }
        }), true)));
        ic6Var.setMaxWidth(yl5.a(ic6Var.getText(), ic6Var.getPaint()) + 1);
        this.k1.setTitle(E0());
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.q(user);
        ((lf0) qi2Var.b).g(user, zc0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        ic6 ic6Var2 = new ic6(context, iwbVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        ic6Var2.setTextSize(1, 12.0f);
        lxb.X(ic6Var2, nwb.B6, iwbVar);
        lxb.G(ic6Var2, nwb.Xc, iwbVar);
        ic6Var2.setText(bm.Q2(kh6.M0(2131744557, null), -1, 0, new Runnable(this) {
            public final i7b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                i7b i7bVar = this.b;
                switch (b) {
                    case 0:
                        gza gzaVar = new gza(i7bVar.getContext());
                        if (!bm.R1() && !bm.v1(i7bVar.f1) && (eVar = i7bVar.f1) != null) {
                            gzaVar.U(eVar);
                        }
                        gzaVar.show();
                        return;
                    default:
                        v11.u(i7bVar.getContext(), kh6.M0(2131744556, null));
                        return;
                }
            }
        }, null));
        ic6Var2.setGravity(17);
        ic6Var2.setMaxWidth(yl5.a(ic6Var2.getText(), ic6Var2.getPaint()));
        frameLayout.addView(ic6Var2, k1f.e(-2, -1, 17));
        lxb.h(nwb.h5, iwbVar, frameLayout);
        this.b.addView(new bn4(getContext()), k1f.c(-1.0f, -1));
        bic bicVar = this.S1;
        if (bicVar != null) {
            bicVar.O(false);
        }
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(this.j1, getContext(), this.a, 0, true, new mq8(this, (byte) 27), this.H0);
        this.S1 = bicVar;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        qi2 qi2Var = this.O1;
        if (qi2Var == null) {
            return null;
        }
        return ((TextView) qi2Var.c).getText();
    }

    @Override
    public final void F() {
        super.F();
        dv7.f(this.a).n(this, dv7.z3);
        dv7.f(this.a).n(this, dv7.B3);
    }

    public final void T0(sgc sgcVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            s76 s76Var = LaunchActivity.H1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    e41 L = m41.b0(S).L(2131624223, kh6.M0(2131744690, null), bm.V2(kh6.G((int) sgcVar.C, "StarsGiftSentPopupInfo", bkc.l(this.Q1))), kh6.M0(2131743137, null), new l57((byte) 4, j));
                    L.j = 5000;
                    L.k(true);
                    if (s76Var != null) {
                        s76Var.c(true);
                    }
                    s5b.v(this.a, false).Q(true);
                } else if (str != null) {
                    m41.b0(S).Q(2131624012, 36, kh6.a0(null, null, 2131743466, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bic bicVar;
        if ((i == dv7.z3 || i == dv7.B3) && (bicVar = this.S1) != null) {
            bicVar.O(true);
        }
    }

    @Override
    public final void show() {
        ys1 ys1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof kw1) {
            kw1 kw1Var = (kw1) Q;
            if (kw1Var.X7() && (ys1Var = kw1Var.a0) != null) {
                ys1Var.V();
            }
        }
        super.show();
    }
}
