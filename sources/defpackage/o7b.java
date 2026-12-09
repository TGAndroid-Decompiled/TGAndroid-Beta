package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class o7b extends wz0 implements zu7 {
    public final FrameLayout O1;
    public bic P1;
    public boolean Q1;

    public o7b(Context context, iwb iwbVar) {
        super(context, null, false, false, iwbVar);
        hf9 hf9Var = this.j1;
        int i = this.s0;
        hf9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new lb9(this, (byte) 15));
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.j1.setItemAnimator(je3Var);
        int i2 = nwb.d6;
        p0(i2);
        I(i2);
        this.k1.setTitle(kh6.M0(2131744741, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        ic6 ic6Var = new ic6(context, iwbVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        ic6Var.setTextSize(1, 12.0f);
        lxb.X(ic6Var, nwb.B6, iwbVar);
        lxb.G(ic6Var, nwb.Xc, iwbVar);
        ic6Var.setText(bm.Q2(kh6.M0(2131744557, null), -1, 0, new n7b(this, (byte) 0), null));
        ic6Var.setGravity(17);
        ic6Var.setMaxWidth(yl5.a(ic6Var.getText(), ic6Var.getPaint()));
        frameLayout.addView(ic6Var, k1f.e(-2, -1, 17));
        lxb.h(nwb.h5, iwbVar, frameLayout);
        this.b.addView(new bn4(getContext()), k1f.c(-1.0f, -1));
        bic bicVar = this.P1;
        if (bicVar != null) {
            bicVar.O(false);
        }
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(this.j1, getContext(), this.a, 0, true, new mq8(this, (byte) 29), this.H0);
        this.P1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        return kh6.M0(2131744741, null);
    }

    @Override
    public final void F() {
        super.F();
        dv7.f(this.a).n(this, dv7.y3);
        dv7.f(this.a).n(this, dv7.B3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bic bicVar;
        if ((i == dv7.y3 || i == dv7.B3) && (bicVar = this.P1) != null) {
            bicVar.O(true);
        }
    }

    @Override
    public final void show() {
        ys1 ys1Var;
        long j = s5b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof kw1) {
            kw1 kw1Var = (kw1) Q;
            if (kw1Var.X7() && (ys1Var = kw1Var.a0) != null) {
                ys1Var.V();
            }
        }
        super.show();
        dv7.f(this.a).b(this, dv7.y3);
        dv7.f(this.a).b(this, dv7.B3);
    }
}
