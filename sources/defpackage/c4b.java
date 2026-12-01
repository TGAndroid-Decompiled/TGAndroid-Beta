package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class c4b extends zy0 implements jr7 {
    public final FrameLayout O1;
    public oec P1;
    public boolean Q1;

    public c4b(Context context, ysb ysbVar) {
        super(context, null, false, false, ysbVar);
        tb9 tb9Var = this.j1;
        int i = this.s0;
        tb9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new k89(this, (byte) 14));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        int i2 = ctb.d6;
        p0(i2);
        I(i2);
        this.k1.setTitle(ve6.M0(2131744800, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        t96 t96Var = new t96(context, ysbVar);
        frameLayout.setPadding(0, gl.M(11.0f), 0, gl.M(11.0f));
        t96Var.setTextSize(1, 12.0f);
        aub.X(t96Var, ctb.B6, ysbVar);
        aub.G(t96Var, ctb.Xc, ysbVar);
        t96Var.setText(gl.O2(ve6.M0(2131744616, null), -1, 0, new hoa(this, (byte) 18), null));
        t96Var.setGravity(17);
        t96Var.setMaxWidth(lj5.a(t96Var.getText(), t96Var.getPaint()));
        frameLayout.addView(t96Var, uxe.e(-2, -1, 17));
        aub.h(ctb.h5, ysbVar, frameLayout);
        this.b.addView(new sl4(getContext()), uxe.c(-1.0f, -1));
        oec oecVar = this.P1;
        if (oecVar != null) {
            oecVar.O(false);
        }
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(this.j1, getContext(), this.a, 0, true, new bn8(this, (byte) 28), this.H0);
        this.P1 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override
    public final CharSequence E0() {
        return ve6.M0(2131744800, null);
    }

    @Override
    public final void F() {
        super.F();
        nr7.f(this.a).n(this, nr7.w3);
        nr7.f(this.a).n(this, nr7.z3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oec oecVar;
        if ((i == nr7.w3 || i == nr7.z3) && (oecVar = this.P1) != null) {
            oecVar.O(true);
        }
    }

    @Override
    public final void show() {
        as1 as1Var;
        long j = i2b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof ov1) {
            ov1 ov1Var = (ov1) Q;
            if (ov1Var.W7() && (as1Var = ov1Var.a0) != null) {
                as1Var.V();
            }
        }
        super.show();
        nr7.f(this.a).b(this, nr7.w3);
        nr7.f(this.a).b(this, nr7.z3);
    }
}
