package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class qgb extends k01 implements r18 {
    public final fk2 R1;
    public final FrameLayout S1;
    public final TLRPC.User T1;
    public final Runnable U1;
    public ksc V1;
    public boolean W1;

    public qgb(Context context, f6c f6cVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, f6cVar);
        this.T1 = user;
        this.U1 = runnable;
        this.t1 = 0.2f;
        v18.f(this.a).b(this, v18.z3);
        v18.f(this.a).b(this, v18.B3);
        D();
        bn9 bn9Var = this.m1;
        int i = this.v0;
        bn9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new fj9(this, (byte) 13));
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.m1.setItemAnimator(pg3Var);
        o0(j6c.c5);
        fk2 fk2Var = new fk2(context, f6cVar, (byte) 6);
        this.R1 = fk2Var;
        ((TextView) fk2Var.c).setText(on6.M0(2131749321, null));
        mi6 mi6Var = (mi6) fk2Var.d;
        mi6Var.setText(TextUtils.concat(cm.V2(on6.a0(null, null, 2131749323, muc.l(user))), " ", cm.G2(cm.S2(on6.M0(2131749322, null).replace(' ', (char) 160), new Runnable(this) {
            public final qgb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                qgb qgbVar = this.b;
                switch (b) {
                    case 0:
                        j8b j8bVar = new j8b(qgbVar.getContext());
                        if (!cm.R1() && !cm.v1(qgbVar.i1) && (eVar = qgbVar.i1) != null) {
                            j8bVar.T(eVar);
                        }
                        j8bVar.show();
                        return;
                    default:
                        l21.u(qgbVar.getContext(), on6.M0(2131744490, null));
                        return;
                }
            }
        }), true)));
        mi6Var.setMaxWidth(pr5.a(mi6Var.getText(), mi6Var.getPaint()) + 1);
        this.n1.setTitle(E0());
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.q(user);
        ((xf0) fk2Var.b).g(user, ld0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        mi6 mi6Var2 = new mi6(context, f6cVar);
        frameLayout.setPadding(0, cm.M(11.0f), 0, cm.M(11.0f));
        mi6Var2.setTextSize(1, 12.0f);
        m7c.X(mi6Var2, j6c.v6, f6cVar);
        m7c.G(mi6Var2, j6c.Rc, f6cVar);
        mi6Var2.setText(cm.Q2(on6.M0(2131744491, null), -1, 0, new Runnable(this) {
            public final qgb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                qgb qgbVar = this.b;
                switch (b) {
                    case 0:
                        j8b j8bVar = new j8b(qgbVar.getContext());
                        if (!cm.R1() && !cm.v1(qgbVar.i1) && (eVar = qgbVar.i1) != null) {
                            j8bVar.T(eVar);
                        }
                        j8bVar.show();
                        return;
                    default:
                        l21.u(qgbVar.getContext(), on6.M0(2131744490, null));
                        return;
                }
            }
        }, null));
        mi6Var2.setGravity(17);
        mi6Var2.setMaxWidth(pr5.a(mi6Var2.getText(), mi6Var2.getPaint()));
        frameLayout.addView(mi6Var2, zdf.e(-2, -1, 17));
        m7c.h(j6c.b5, f6cVar, frameLayout);
        this.b.addView(new jr4(getContext()), zdf.c(-1.0f, -1));
        ksc kscVar = this.V1;
        if (kscVar != null) {
            kscVar.O(false);
        }
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.a, 0, true, new zx8(this, (byte) 27), this.K0);
        this.V1 = kscVar;
        return kscVar;
    }

    @Override
    public final void C() {
        super.C();
        v18.f(this.a).n(this, v18.z3);
        v18.f(this.a).n(this, v18.B3);
    }

    @Override
    public final CharSequence E0() {
        fk2 fk2Var = this.R1;
        if (fk2Var == null) {
            return null;
        }
        return ((TextView) fk2Var.c).getText();
    }

    public final void T0(zqc zqcVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.U1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            vd6 vd6Var = LaunchActivity.L1.z0;
            if (S != null) {
                if (bool.booleanValue()) {
                    w41 L = d51.b0(S).L(2131624236, on6.M0(2131744624, null), cm.V2(on6.G((int) zqcVar.C, "StarsGiftSentPopupInfo", muc.l(this.T1))), on6.M0(2131743071, null), new qb7((byte) 4, j));
                    L.j = 5000;
                    L.k(true);
                    if (vd6Var != null) {
                        vd6Var.c(true);
                    }
                    afb.v(this.a, false).Q(true);
                } else if (str != null) {
                    d51.b0(S).Q(2131624012, 36, on6.a0(null, null, 2131743400, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ksc kscVar;
        if ((i == v18.z3 || i == v18.B3) && (kscVar = this.V1) != null) {
            kscVar.O(true);
        }
    }

    @Override
    public final void show() {
        ot1 ot1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof zw1) {
            zw1 zw1Var = (zw1) Q;
            if (zw1Var.b8() && (ot1Var = zw1Var.d0) != null) {
                ot1Var.V();
            }
        }
        super.show();
    }
}
