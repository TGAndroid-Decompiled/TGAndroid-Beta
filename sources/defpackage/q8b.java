package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class q8b extends wz0 implements kv7 {
    public final cj2 O1;
    public final FrameLayout P1;
    public final TLRPC.User Q1;
    public final Runnable R1;
    public kjc S1;
    public boolean T1;

    public q8b(Context context, rxb rxbVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, rxbVar);
        this.Q1 = user;
        this.R1 = runnable;
        this.q1 = 0.2f;
        ov7.f(this.a).b(this, ov7.z3);
        ov7.f(this.a).b(this, ov7.B3);
        G();
        ag9 ag9Var = this.j1;
        int i = this.s0;
        ag9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new dc9(this, (byte) 13));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        p0(vxb.c5);
        cj2 cj2Var = new cj2(context, rxbVar, (byte) 6);
        this.O1 = cj2Var;
        ((TextView) cj2Var.c).setText(fi6.M0(2131749345, null));
        dd6 dd6Var = (dd6) cj2Var.d;
        dd6Var.setText(TextUtils.concat(bm.V2(fi6.a0(null, null, 2131749347, klc.l(user))), " ", bm.G2(bm.S2(fi6.M0(2131749346, null).replace(' ', (char) 160), new Runnable(this) {
            public final q8b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                q8b q8bVar = this.b;
                switch (b) {
                    case 0:
                        k0b k0bVar = new k0b(q8bVar.getContext());
                        if (!bm.R1() && !bm.v1(q8bVar.f1) && (eVar = q8bVar.f1) != null) {
                            k0bVar.U(eVar);
                        }
                        k0bVar.show();
                        return;
                    default:
                        v11.u(q8bVar.getContext(), fi6.M0(2131744526, null));
                        return;
                }
            }
        }), true)));
        dd6Var.setMaxWidth(sm5.a(dd6Var.getText(), dd6Var.getPaint()) + 1);
        this.k1.setTitle(E0());
        ad0 ad0Var = new ad0((rxb) null);
        ad0Var.q(user);
        ((mf0) cj2Var.b).g(user, ad0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        dd6 dd6Var2 = new dd6(context, rxbVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        dd6Var2.setTextSize(1, 12.0f);
        xyb.X(dd6Var2, vxb.v6, rxbVar);
        xyb.G(dd6Var2, vxb.Rc, rxbVar);
        dd6Var2.setText(bm.Q2(fi6.M0(2131744527, null), -1, 0, new Runnable(this) {
            public final q8b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                q8b q8bVar = this.b;
                switch (b) {
                    case 0:
                        k0b k0bVar = new k0b(q8bVar.getContext());
                        if (!bm.R1() && !bm.v1(q8bVar.f1) && (eVar = q8bVar.f1) != null) {
                            k0bVar.U(eVar);
                        }
                        k0bVar.show();
                        return;
                    default:
                        v11.u(q8bVar.getContext(), fi6.M0(2131744526, null));
                        return;
                }
            }
        }, null));
        dd6Var2.setGravity(17);
        dd6Var2.setMaxWidth(sm5.a(dd6Var2.getText(), dd6Var2.getPaint()));
        frameLayout.addView(dd6Var2, x2f.e(-2, -1, 17));
        xyb.h(vxb.b5, rxbVar, frameLayout);
        this.b.addView(new on4(getContext()), x2f.c(-1.0f, -1));
        kjc kjcVar = this.S1;
        if (kjcVar != null) {
            kjcVar.O(false);
        }
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(this.j1, getContext(), this.a, 0, true, new cr8(this, (byte) 27), this.H0);
        this.S1 = kjcVar;
        return kjcVar;
    }

    @Override
    public final void E() {
        super.E();
        ov7.f(this.a).n(this, ov7.z3);
        ov7.f(this.a).n(this, ov7.B3);
    }

    @Override
    public final CharSequence E0() {
        cj2 cj2Var = this.O1;
        if (cj2Var == null) {
            return null;
        }
        return ((TextView) cj2Var.c).getText();
    }

    public final void T0(zhc zhcVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            l86 l86Var = LaunchActivity.I1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    e41 L = m41.b0(S).L(2131624223, fi6.M0(2131744660, null), bm.V2(fi6.G((int) zhcVar.C, "StarsGiftSentPopupInfo", klc.l(this.Q1))), fi6.M0(2131743107, null), new u57((byte) 4, j));
                    L.j = 5000;
                    L.k(true);
                    if (l86Var != null) {
                        l86Var.c(true);
                    }
                    a7b.v(this.a, false).Q(true);
                } else if (str != null) {
                    m41.b0(S).Q(2131624012, 36, fi6.a0(null, null, 2131743436, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kjc kjcVar;
        if ((i == ov7.z3 || i == ov7.B3) && (kjcVar = this.S1) != null) {
            kjcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ws1 ws1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            gw1 gw1Var = (gw1) Q;
            if (gw1Var.U7() && (ws1Var = gw1Var.a0) != null) {
                ws1Var.V();
            }
        }
        super.show();
    }
}
