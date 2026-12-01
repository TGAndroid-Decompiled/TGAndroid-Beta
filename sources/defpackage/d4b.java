package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d4b extends zy0 implements kr7 {
    public final FrameLayout O1;
    public qec P1;
    public boolean Q1;

    public d4b(Context context, atb atbVar) {
        super(context, null, false, false, atbVar);
        ub9 ub9Var = this.j1;
        int i = this.s0;
        ub9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new l89(this, (byte) 14));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        int i2 = etb.d6;
        p0(i2);
        I(i2);
        this.k1.setTitle(ue6.M0(2131744798, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        t96 t96Var = new t96(context, atbVar);
        frameLayout.setPadding(0, gl.M(11.0f), 0, gl.M(11.0f));
        t96Var.setTextSize(1, 12.0f);
        cub.X(t96Var, etb.B6, atbVar);
        cub.G(t96Var, etb.Xc, atbVar);
        t96Var.setText(gl.O2(ue6.M0(2131744614, null), -1, 0, new ona(this, (byte) 20), null));
        t96Var.setGravity(17);
        t96Var.setMaxWidth(kj5.a(t96Var.getText(), t96Var.getPaint()));
        frameLayout.addView(t96Var, vxe.e(-2, -1, 17));
        cub.h(etb.h5, atbVar, frameLayout);
        this.b.addView(new rl4(getContext()), vxe.c(-1.0f, -1));
        qec qecVar = this.P1;
        if (qecVar != null) {
            qecVar.O(false);
        }
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(this.j1, getContext(), this.a, 0, true, new cn8(this, (byte) 28), this.H0);
        this.P1 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131744798, null);
    }

    @Override
    public final void F() {
        super.F();
        or7.f(this.a).n(this, or7.w3);
        or7.f(this.a).n(this, or7.z3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qec qecVar;
        if ((i == or7.w3 || i == or7.z3) && (qecVar = this.P1) != null) {
            qecVar.O(true);
        }
    }

    @Override
    public final void show() {
        as1 as1Var;
        long j = j2b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof ov1) {
            ov1 ov1Var = (ov1) Q;
            if (ov1Var.X7() && (as1Var = ov1Var.a0) != null) {
                as1Var.V();
            }
        }
        super.show();
        or7.f(this.a).b(this, or7.w3);
        or7.f(this.a).b(this, or7.z3);
    }
}
