package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class c9b extends wz0 implements qv7 {
    public final FrameLayout O1;
    public vjc P1;
    public boolean Q1;

    public c9b(Context context, cyb cybVar) {
        super(context, null, false, false, cybVar);
        gg9 gg9Var = this.j1;
        int i = this.s0;
        gg9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new jc9(this, (byte) 15));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        int i2 = gyb.X5;
        p0(i2);
        I(i2);
        this.k1.setTitle(ki6.M0(2131744711, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        id6 id6Var = new id6(context, cybVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        id6Var.setTextSize(1, 12.0f);
        izb.X(id6Var, gyb.v6, cybVar);
        izb.G(id6Var, gyb.Rc, cybVar);
        id6Var.setText(bm.Q2(ki6.M0(2131744527, null), -1, 0, new g8b(this, (byte) 2), null));
        id6Var.setGravity(17);
        id6Var.setMaxWidth(xm5.a(id6Var.getText(), id6Var.getPaint()));
        frameLayout.addView(id6Var, l3f.e(-2, -1, 17));
        izb.h(gyb.b5, cybVar, frameLayout);
        this.b.addView(new rn4(getContext()), l3f.c(-1.0f, -1));
        vjc vjcVar = this.P1;
        if (vjcVar != null) {
            vjcVar.O(false);
        }
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(this.j1, getContext(), this.a, 0, true, new ir8(this, (byte) 29), this.H0);
        this.P1 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override
    public final CharSequence E0() {
        return ki6.M0(2131744711, null);
    }

    @Override
    public final void F() {
        super.F();
        uv7.f(this.a).n(this, uv7.y3);
        uv7.f(this.a).n(this, uv7.B3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vjc vjcVar;
        if ((i == uv7.y3 || i == uv7.B3) && (vjcVar = this.P1) != null) {
            vjcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ws1 ws1Var;
        long j = g7b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            gw1 gw1Var = (gw1) Q;
            if (gw1Var.U7() && (ws1Var = gw1Var.a0) != null) {
                ws1Var.V();
            }
        }
        super.show();
        uv7.f(this.a).b(this, uv7.y3);
        uv7.f(this.a).b(this, uv7.B3);
    }
}
