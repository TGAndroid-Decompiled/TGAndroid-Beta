package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vab extends sz0 implements tw7 {
    public final FrameLayout O1;
    public jmc P1;
    public boolean Q1;

    public vab(Context context, k0c k0cVar) {
        super(context, (e) null, false, false, k0cVar);
        bi9 bi9Var = this.j1;
        int i = this.s0;
        bi9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new fe9(this, (byte) 15));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.j1.setItemAnimator(qe3Var);
        int i2 = p0c.X5;
        q0(i2);
        H(i2);
        this.k1.setTitle(wi6.M0(2131744632, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        ud6 ud6Var = new ud6(context, k0cVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        ud6Var.setTextSize(1, 12.0f);
        r1c.X(ud6Var, p0c.v6, k0cVar);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        ud6Var.setText(bm.R2(wi6.M0(2131744448, null), -1, 0, new jha(this, (byte) 29), null));
        ud6Var.setGravity(17);
        ud6Var.setMaxWidth(in5.a(ud6Var.getText(), ud6Var.getPaint()));
        frameLayout.addView(ud6Var, o6f.e(-2, -1, 17));
        r1c.h(p0c.b5, k0cVar, frameLayout);
        this.b.addView(new on4(getContext()), o6f.c(-1.0f, -1));
        jmc jmcVar = this.P1;
        if (jmcVar != null) {
            jmcVar.O(false);
        }
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.a, 0, true, new ys8(this, (byte) 29), this.H0);
        this.P1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final void E() {
        super.E();
        xw7.f(this.a).n(this, xw7.B3);
        xw7.f(this.a).n(this, xw7.E3);
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131744632, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jmc jmcVar;
        if ((i == xw7.B3 || i == xw7.E3) && (jmcVar = this.P1) != null) {
            jmcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ps1 ps1Var;
        long j = a9b.v(this.a, false).m().amount;
        e R = LaunchActivity.R();
        if (R instanceof zv1) {
            zv1 zv1Var = (zv1) R;
            if (zv1Var.V7() && (ps1Var = zv1Var.b0) != null) {
                ps1Var.V();
            }
        }
        super.show();
        xw7.f(this.a).b(this, xw7.B3);
        xw7.f(this.a).b(this, xw7.E3);
    }
}
