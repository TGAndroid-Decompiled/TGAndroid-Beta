package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class s1b extends oy0 implements ap7 {
    public final FrameLayout S1;
    public ccc T1;
    public boolean U1;

    public s1b(Context context, kqb kqbVar) {
        super(context, null, false, false, kqbVar);
        l99 l99Var = this.n1;
        int i = this.u0;
        l99Var.setPadding(i, 0, i, 0);
        this.n1.setOnItemClickListener(new b69(this, (byte) 14));
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.n1.setItemAnimator(ic3Var);
        int i2 = pqb.d6;
        t0(i2);
        L(i2);
        this.o1.setTitle(sc6.M0(2131744800, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        s76 s76Var = new s76(context, kqbVar);
        frameLayout.setPadding(0, gl.M(11.0f), 0, gl.M(11.0f));
        s76Var.setTextSize(1, 12.0f);
        nrb.X(s76Var, pqb.B6, kqbVar);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        s76Var.setText(gl.O2(sc6.M0(2131744616, null), -1, 0, new epa(this, (byte) 15), null));
        s76Var.setGravity(17);
        s76Var.setMaxWidth(jh5.a(s76Var.getText(), s76Var.getPaint()));
        frameLayout.addView(s76Var, que.e(-2, -1, 17));
        nrb.h(pqb.h5, kqbVar, frameLayout);
        this.b.addView(new pk4(getContext()), que.c(-1.0f, -1));
        ccc cccVar = this.T1;
        if (cccVar != null) {
            cccVar.O(false);
        }
    }

    @Override
    public final void H() {
        super.H();
        ep7.f(this.a).n(this, ep7.x3);
        ep7.f(this.a).n(this, ep7.A3);
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(this.n1, getContext(), this.a, 0, true, new jl8(this, (byte) 27), this.J0);
        this.T1 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        return sc6.M0(2131744800, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ccc cccVar;
        if ((i == ep7.x3 || i == ep7.A3) && (cccVar = this.T1) != null) {
            cccVar.O(true);
        }
    }

    @Override
    public final void show() {
        pr1 pr1Var;
        long j = wza.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof cv1) {
            cv1 cv1Var = (cv1) Q;
            if (cv1Var.X7() && (pr1Var = cv1Var.a0) != null) {
                pr1Var.U();
            }
        }
        super.show();
        ep7.f(this.a).b(this, ep7.x3);
        ep7.f(this.a).b(this, ep7.A3);
    }
}
