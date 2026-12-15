package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class a9b extends wz0 implements ov7 {
    public final FrameLayout O1;
    public tjc P1;
    public boolean Q1;

    public a9b(Context context, ayb aybVar) {
        super(context, null, false, false, aybVar);
        eg9 eg9Var = this.j1;
        int i = this.s0;
        eg9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new hc9(this, (byte) 15));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        int i2 = eyb.X5;
        p0(i2);
        I(i2);
        this.k1.setTitle(ii6.M0(2131744711, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        gd6 gd6Var = new gd6(context, aybVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        gd6Var.setTextSize(1, 12.0f);
        gzb.X(gd6Var, eyb.v6, aybVar);
        gzb.G(gd6Var, eyb.Rc, aybVar);
        gd6Var.setText(bm.Q2(ii6.M0(2131744527, null), -1, 0, new y8b(this, (byte) 1), null));
        gd6Var.setGravity(17);
        gd6Var.setMaxWidth(vm5.a(gd6Var.getText(), gd6Var.getPaint()));
        frameLayout.addView(gd6Var, j3f.e(-2, -1, 17));
        gzb.h(eyb.b5, aybVar, frameLayout);
        this.b.addView(new rn4(getContext()), j3f.c(-1.0f, -1));
        tjc tjcVar = this.P1;
        if (tjcVar != null) {
            tjcVar.O(false);
        }
    }

    @Override
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(this.j1, getContext(), this.a, 0, true, new gr8(this, (byte) 29), this.H0);
        this.P1 = tjcVar;
        tjcVar.r = false;
        return tjcVar;
    }

    @Override
    public final CharSequence E0() {
        return ii6.M0(2131744711, null);
    }

    @Override
    public final void F() {
        super.F();
        sv7.f(this.a).n(this, sv7.y3);
        sv7.f(this.a).n(this, sv7.B3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tjc tjcVar;
        if ((i == sv7.y3 || i == sv7.B3) && (tjcVar = this.P1) != null) {
            tjcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ws1 ws1Var;
        long j = e7b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            gw1 gw1Var = (gw1) Q;
            if (gw1Var.U7() && (ws1Var = gw1Var.a0) != null) {
                ws1Var.V();
            }
        }
        super.show();
        sv7.f(this.a).b(this, sv7.y3);
        sv7.f(this.a).b(this, sv7.B3);
    }
}
