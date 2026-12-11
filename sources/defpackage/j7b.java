package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class j7b extends wz0 implements nu7 {
    public final FrameLayout O1;
    public rhc P1;
    public boolean Q1;

    public j7b(Context context, ewb ewbVar) {
        super(context, null, false, false, ewbVar);
        ye9 ye9Var = this.j1;
        int i = this.s0;
        ye9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new cb9(this, (byte) 15));
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        this.j1.setItemAnimator(he3Var);
        int i2 = jwb.d6;
        p0(i2);
        H(i2);
        this.k1.setTitle(jh6.M0(2131744727, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        hc6 hc6Var = new hc6(context, ewbVar);
        frameLayout.setPadding(0, am.M(11.0f), 0, am.M(11.0f));
        hc6Var.setTextSize(1, 12.0f);
        hxb.X(hc6Var, jwb.B6, ewbVar);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        hc6Var.setText(am.Q2(jh6.M0(2131744543, null), -1, 0, new jia(this, (byte) 28), null));
        hc6Var.setGravity(17);
        hc6Var.setMaxWidth(xl5.a(hc6Var.getText(), hc6Var.getPaint()));
        frameLayout.addView(hc6Var, b1f.e(-2, -1, 17));
        hxb.h(jwb.h5, ewbVar, frameLayout);
        this.b.addView(new an4(getContext()), b1f.c(-1.0f, -1));
        rhc rhcVar = this.P1;
        if (rhcVar != null) {
            rhcVar.O(false);
        }
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.a, 0, true, new cq8(this, (byte) 29), this.H0);
        this.P1 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override
    public final void E() {
        super.E();
        ru7.f(this.a).n(this, ru7.y3);
        ru7.f(this.a).n(this, ru7.B3);
    }

    @Override
    public final CharSequence E0() {
        return jh6.M0(2131744727, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rhc rhcVar;
        if ((i == ru7.y3 || i == ru7.B3) && (rhcVar = this.P1) != null) {
            rhcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ws1 ws1Var;
        long j = o5b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof hw1) {
            hw1 hw1Var = (hw1) Q;
            if (hw1Var.Y7() && (ws1Var = hw1Var.a0) != null) {
                ws1Var.V();
            }
        }
        super.show();
        ru7.f(this.a).b(this, ru7.y3);
        ru7.f(this.a).b(this, ru7.B3);
    }
}
