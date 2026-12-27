package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hib extends e11 implements a38 {
    public final zk2 R1;
    public final FrameLayout S1;
    public final TLRPC.User T1;
    public final Runnable U1;
    public wde V1;
    public boolean W1;

    public hib(Context context, krd krdVar, TLRPC.User user, Runnable runnable) {
        super(context, (e) null, false, false, krdVar);
        this.T1 = user;
        this.U1 = runnable;
        this.t1 = 0.2f;
        e38.f(this.a).b(this, e38.C3);
        e38.f(this.a).b(this, e38.E3);
        D();
        oo9 oo9Var = this.m1;
        int i = this.v0;
        oo9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new ig9(this, (byte) 14));
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.m1.setItemAnimator(lh3Var);
        q0(ord.c5);
        zk2 zk2Var = new zk2(context, krdVar, (byte) 6);
        this.R1 = zk2Var;
        ((TextView) zk2Var.c).setText(qo6.M0(2131749278, null));
        pj6 pj6Var = (pj6) zk2Var.d;
        pj6Var.setText(TextUtils.concat(an.X2(qo6.a0(null, null, 2131749280, zfe.l(user))), " ", an.I2(an.U2(qo6.M0(2131749279, null).replace(' ', (char) 160), new Runnable(this) {
            public final hib b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                hib hibVar = this.b;
                switch (b) {
                    case 0:
                        y9b y9bVar = new y9b(hibVar.getContext());
                        if (!an.S1() && !an.w1(hibVar.i1) && (eVar = hibVar.i1) != null) {
                            y9bVar.U(eVar);
                        }
                        y9bVar.show();
                        return;
                    default:
                        g31.u(hibVar.getContext(), qo6.M0(2131744419, null));
                        return;
                }
            }
        }), true)));
        pj6Var.setMaxWidth(ns5.a(pj6Var.getText(), pj6Var.getPaint()) + 1);
        this.n1.setTitle(F0());
        je0 je0Var = new je0((krd) null);
        je0Var.q(user);
        ((vg0) zk2Var.b).g(user, je0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        pj6 pj6Var2 = new pj6(context, krdVar);
        frameLayout.setPadding(0, an.M(11.0f), 0, an.M(11.0f));
        pj6Var2.setTextSize(1, 12.0f);
        qsd.X(pj6Var2, ord.v6, krdVar);
        qsd.G(pj6Var2, ord.Rc, krdVar);
        pj6Var2.setText(an.S2(qo6.M0(2131744420, null), -1, 0, new Runnable(this) {
            public final hib b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                hib hibVar = this.b;
                switch (b) {
                    case 0:
                        y9b y9bVar = new y9b(hibVar.getContext());
                        if (!an.S1() && !an.w1(hibVar.i1) && (eVar = hibVar.i1) != null) {
                            y9bVar.U(eVar);
                        }
                        y9bVar.show();
                        return;
                    default:
                        g31.u(hibVar.getContext(), qo6.M0(2131744419, null));
                        return;
                }
            }
        }, null));
        pj6Var2.setGravity(17);
        pj6Var2.setMaxWidth(ns5.a(pj6Var2.getText(), pj6Var2.getPaint()));
        frameLayout.addView(pj6Var2, tzg.e(-2, -1, 17));
        qsd.h(ord.b5, krdVar, frameLayout);
        this.b.addView(new hs4(getContext()), tzg.c(-1.0f, -1));
        wde wdeVar = this.V1;
        if (wdeVar != null) {
            wdeVar.O(false);
        }
    }

    @Override
    public final void C() {
        super.C();
        e38.f(this.a).n(this, e38.C3);
        e38.f(this.a).n(this, e38.E3);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.a, 0, true, new hz8(this, (byte) 27), this.K0);
        this.V1 = wdeVar;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        zk2 zk2Var = this.R1;
        if (zk2Var == null) {
            return null;
        }
        return ((TextView) zk2Var.c).getText();
    }

    public final void U0(lce lceVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.U1) != null) {
                runnable.run();
            }
            super.dismiss();
            e T = LaunchActivity.T();
            ve6 ve6Var = LaunchActivity.N1.z0;
            if (T != null) {
                if (bool.booleanValue()) {
                    q51 L = x51.b0(T).L(2131624237, qo6.M0(2131744553, null), an.X2(qo6.G((int) lceVar.C, "StarsGiftSentPopupInfo", zfe.l(this.T1))), qo6.M0(2131742998, null), new vc7((byte) 4, j));
                    L.j = 5000;
                    L.k(true);
                    if (ve6Var != null) {
                        ve6Var.c(true);
                    }
                    sgb.v(this.a, false).Q(true);
                } else if (str != null) {
                    x51.b0(T).Q(2131624012, 36, qo6.a0(null, null, 2131743327, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wde wdeVar;
        if ((i == e38.C3 || i == e38.E3) && (wdeVar = this.V1) != null) {
            wdeVar.O(true);
        }
    }

    @Override
    public final void show() {
        eu1 eu1Var;
        e R = LaunchActivity.R();
        if (R instanceof rx1) {
            rx1 rx1Var = (rx1) R;
            if (rx1Var.g8() && (eu1Var = rx1Var.e0) != null) {
                eu1Var.W();
            }
        }
        super.show();
    }
}
