package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d7b extends d01 implements uv7 {
    public final mi2 R1;
    public final FrameLayout S1;
    public final qzc T1;
    public final Runnable U1;
    public o4f V1;
    public boolean W1;

    public d7b(Context context, wie wieVar, qzc qzcVar, Runnable runnable) {
        super(context, (e) null, false, false, wieVar);
        this.T1 = qzcVar;
        this.U1 = runnable;
        this.t1 = 0.2f;
        yv7.f(this.a).b(this, yv7.C3);
        yv7.f(this.a).b(this, yv7.E3);
        D();
        kf9 kf9Var = this.m1;
        int i = this.v0;
        kf9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new i79(this, (byte) 14));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.m1.setItemAnimator(qe3Var);
        q0(aje.c5);
        mi2 mi2Var = new mi2(context, wieVar, (byte) 6);
        this.R1 = mi2Var;
        ((TextView) mi2Var.c).setText(ki6.M0(2131749278, null));
        kd6 kd6Var = (kd6) mi2Var.d;
        kd6Var.setText(TextUtils.concat(nm.X2(ki6.a0(null, null, 2131749280, n6f.l(qzcVar))), " ", nm.I2(nm.U2(ki6.M0(2131749279, null).replace(' ', (char) 160), new Runnable(this) {
            public final d7b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                d7b d7bVar = this.b;
                switch (b) {
                    case 0:
                        wya wyaVar = new wya(d7bVar.getContext());
                        if (!nm.S1() && !nm.w1(d7bVar.i1) && (eVar = d7bVar.i1) != null) {
                            wyaVar.U(eVar);
                        }
                        wyaVar.show();
                        return;
                    default:
                        e21.u(d7bVar.getContext(), ki6.M0(2131744419, null));
                        return;
                }
            }
        }), true)));
        kd6Var.setMaxWidth(ym5.a(kd6Var.getText(), kd6Var.getPaint()) + 1);
        this.n1.setTitle(F0());
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.p(qzcVar);
        ((cg0) mi2Var.b).g(qzcVar, sd0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        kd6 kd6Var2 = new kd6(context, wieVar);
        frameLayout.setPadding(0, nm.M(11.0f), 0, nm.M(11.0f));
        kd6Var2.setTextSize(1, 12.0f);
        cke.X(kd6Var2, aje.v6, wieVar);
        cke.G(kd6Var2, aje.Rc, wieVar);
        kd6Var2.setText(nm.S2(ki6.M0(2131744420, null), -1, 0, new Runnable(this) {
            public final d7b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                d7b d7bVar = this.b;
                switch (b) {
                    case 0:
                        wya wyaVar = new wya(d7bVar.getContext());
                        if (!nm.S1() && !nm.w1(d7bVar.i1) && (eVar = d7bVar.i1) != null) {
                            wyaVar.U(eVar);
                        }
                        wyaVar.show();
                        return;
                    default:
                        e21.u(d7bVar.getContext(), ki6.M0(2131744419, null));
                        return;
                }
            }
        }, null));
        kd6Var2.setGravity(17);
        kd6Var2.setMaxWidth(ym5.a(kd6Var2.getText(), kd6Var2.getPaint()));
        frameLayout.addView(kd6Var2, nqh.e(-2, -1, 17));
        cke.h(aje.b5, wieVar, frameLayout);
        this.b.addView(new lo4(getContext()), nqh.c(-1.0f, -1));
        o4f o4fVar = this.V1;
        if (o4fVar != null) {
            o4fVar.O(false);
        }
    }

    @Override
    public final void C() {
        super.C();
        yv7.f(this.a).n(this, yv7.C3);
        yv7.f(this.a).n(this, yv7.E3);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(this.m1, getContext(), this.a, 0, true, new xq8(this, (byte) 27), this.K0);
        this.V1 = o4fVar;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        mi2 mi2Var = this.R1;
        if (mi2Var == null) {
            return null;
        }
        return ((TextView) mi2Var.c).getText();
    }

    public final void U0(d3f d3fVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.U1) != null) {
                runnable.run();
            }
            super.dismiss();
            e T = LaunchActivity.T();
            u86 u86Var = LaunchActivity.N1.z0;
            if (T != null) {
                if (bool.booleanValue()) {
                    n41 L = u41.b0(T).L(2131624237, ki6.M0(2131744553, null), nm.X2(ki6.G((int) d3fVar.C, "StarsGiftSentPopupInfo", n6f.l(this.T1))), ki6.M0(2131742998, null), new y57((byte) 4, j));
                    L.j = 5000;
                    L.k(true);
                    if (u86Var != null) {
                        u86Var.c(true);
                    }
                    o5b.v(this.a, false).Q(true);
                } else if (str != null) {
                    u41.b0(T).Q(2131624012, 36, ki6.a0(null, null, 2131743327, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o4f o4fVar;
        if ((i == yv7.C3 || i == yv7.E3) && (o4fVar = this.V1) != null) {
            o4fVar.O(true);
        }
    }

    @Override
    public final void show() {
        rs1 rs1Var;
        e R = LaunchActivity.R();
        if (R instanceof yv1) {
            yv1 yv1Var = (yv1) R;
            if (yv1Var.g8() && (rs1Var = yv1Var.e0) != null) {
                rs1Var.W();
            }
        }
        super.show();
    }
}
