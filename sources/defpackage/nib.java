package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class nib extends k11 implements f38 {
    public final il2 R1;
    public final FrameLayout S1;
    public final TLRPC.User T1;
    public final Runnable U1;
    public suc V1;
    public boolean W1;

    public nib(Context context, h8c h8cVar, TLRPC.User user, Runnable runnable) {
        super(context, (e) null, false, false, h8cVar);
        this.T1 = user;
        this.U1 = runnable;
        this.t1 = 0.2f;
        j38.f(this.a).b(this, j38.C3);
        j38.f(this.a).b(this, j38.E3);
        E();
        uo9 uo9Var = this.m1;
        int i = this.v0;
        uo9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new ng9(this, (byte) 14));
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.m1.setItemAnimator(th3Var);
        p0(l8c.c5);
        il2 il2Var = new il2(context, h8cVar, (byte) 6);
        this.R1 = il2Var;
        ((TextView) il2Var.c).setText(xo6.M0(2131749275, null));
        vj6 vj6Var = (vj6) il2Var.d;
        vj6Var.setText(TextUtils.concat(cn.W2(xo6.a0(null, null, 2131749277, uwc.l(user))), " ", cn.H2(cn.T2(xo6.M0(2131749276, null).replace(' ', (char) 160), new Runnable(this) {
            public final nib b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                nib nibVar = this.b;
                switch (b) {
                    case 0:
                        fab fabVar = new fab(nibVar.getContext());
                        if (!cn.S1() && !cn.w1(nibVar.i1) && (eVar = nibVar.i1) != null) {
                            fabVar.U(eVar);
                        }
                        fabVar.show();
                        return;
                    default:
                        m31.u(nibVar.getContext(), xo6.M0(2131744416, null));
                        return;
                }
            }
        }), true)));
        vj6Var.setMaxWidth(ws5.a(vj6Var.getText(), vj6Var.getPaint()) + 1);
        this.n1.setTitle(F0());
        le0 le0Var = new le0((h8c) null);
        le0Var.q(user);
        ((yg0) il2Var.b).g(user, le0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        vj6 vj6Var2 = new vj6(context, h8cVar);
        frameLayout.setPadding(0, cn.M(11.0f), 0, cn.M(11.0f));
        vj6Var2.setTextSize(1, 12.0f);
        n9c.X(vj6Var2, l8c.v6, h8cVar);
        n9c.G(vj6Var2, l8c.Rc, h8cVar);
        vj6Var2.setText(cn.R2(xo6.M0(2131744417, null), -1, 0, new Runnable(this) {
            public final nib b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                nib nibVar = this.b;
                switch (b) {
                    case 0:
                        fab fabVar = new fab(nibVar.getContext());
                        if (!cn.S1() && !cn.w1(nibVar.i1) && (eVar = nibVar.i1) != null) {
                            fabVar.U(eVar);
                        }
                        fabVar.show();
                        return;
                    default:
                        m31.u(nibVar.getContext(), xo6.M0(2131744416, null));
                        return;
                }
            }
        }, null));
        vj6Var2.setGravity(17);
        vj6Var2.setMaxWidth(ws5.a(vj6Var2.getText(), vj6Var2.getPaint()));
        frameLayout.addView(vj6Var2, mgf.e(-2, -1, 17));
        n9c.h(l8c.b5, h8cVar, frameLayout);
        this.b.addView(new ps4(getContext()), mgf.c(-1.0f, -1));
        suc sucVar = this.V1;
        if (sucVar != null) {
            sucVar.O(false);
        }
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.a, 0, true, new mz8(this, (byte) 27), this.K0);
        this.V1 = sucVar;
        return sucVar;
    }

    @Override
    public final void D() {
        super.D();
        j38.f(this.a).n(this, j38.C3);
        j38.f(this.a).n(this, j38.E3);
    }

    @Override
    public final CharSequence F0() {
        il2 il2Var = this.R1;
        if (il2Var == null) {
            return null;
        }
        return ((TextView) il2Var.c).getText();
    }

    public final void U0(htc htcVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.U1) != null) {
                runnable.run();
            }
            super.dismiss();
            e T = LaunchActivity.T();
            df6 df6Var = LaunchActivity.O1.z0;
            if (T != null) {
                if (bool.booleanValue()) {
                    w51 L = d61.b0(T).L(2131624237, xo6.M0(2131744550, null), cn.W2(xo6.G((int) htcVar.C, "StarsGiftSentPopupInfo", uwc.l(this.T1))), xo6.M0(2131742995, null), new dd7((byte) 4, j));
                    L.j = 5000;
                    L.k(true);
                    if (df6Var != null) {
                        df6Var.c(true);
                    }
                    ygb.v(this.a, false).Q(true);
                } else if (str != null) {
                    d61.b0(T).Q(2131624012, 36, xo6.a0(null, null, 2131743324, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        suc sucVar;
        if ((i == j38.C3 || i == j38.E3) && (sucVar = this.V1) != null) {
            sucVar.O(true);
        }
    }

    @Override
    public final void show() {
        lu1 lu1Var;
        e R = LaunchActivity.R();
        if (R instanceof yx1) {
            yx1 yx1Var = (yx1) R;
            if (yx1Var.c8() && (lu1Var = yx1Var.e0) != null) {
                lu1Var.W();
            }
        }
        super.show();
    }
}
