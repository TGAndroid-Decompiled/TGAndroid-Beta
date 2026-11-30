package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hkb extends oy0 implements ap7 {
    public final nj S1;
    public final ah2 T1;
    public final FrameLayout U1;
    public Runnable V1;
    public int W1;
    public ccc X1;

    public hkb(Context context, kqb kqbVar, nj njVar, Runnable runnable) {
        super(context, null, false, false, kqbVar);
        this.u1 = 0.2f;
        this.V1 = runnable;
        J();
        l99 l99Var = this.n1;
        int i = this.u0;
        l99Var.setPadding(i, 0, i, 0);
        this.n1.setOnItemClickListener(new b69(this, (byte) 20));
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.n1.setItemAnimator(ic3Var);
        s0(pqb.v0(pqb.h5, kqbVar));
        this.S1 = njVar;
        ah2 ah2Var = new ah2(context, kqbVar, (byte) 7);
        this.T1 = ah2Var;
        ((TextView) ah2Var.c).setText(sc6.a0(null, null, 2131743690, nj.j(njVar.b - wza.v(this.a, true).p().b, oj.b).d()));
        ((TextView) ah2Var.d).setVisibility(8);
        this.o1.setTitle(K0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        d51 d51Var = new d51(this.J0, getContext(), true);
        d51Var.setRoundRadius(24);
        frameLayout.addView(d51Var, que.t(-1, 48, 17, 20, 24, 20, 20));
        d51Var.i(sc6.M0(2131751998, null), false, true);
        d51Var.setOnClickListener(new ava(this, (byte) 15));
        ccc cccVar = this.X1;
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
        ccc cccVar = new ccc(this.n1, getContext(), this.a, 0, true, new bbb(this, (byte) 4), this.J0);
        this.X1 = cccVar;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        ah2 ah2Var = this.T1;
        if (ah2Var == null) {
            return null;
        }
        return ((TextView) ah2Var.c).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == ep7.x3 || i == ep7.A3) {
            ccc cccVar = this.X1;
            if (cccVar != null) {
                cccVar.O(true);
            }
            nj p = wza.v(this.a, true).p();
            nj njVar = this.S1;
            ((TextView) this.T1.c).setText(sc6.a0(null, null, 2131743690, nj.j(njVar.b - p.b, oj.b).d()));
            ky0 ky0Var = this.o1;
            if (ky0Var != null) {
                ky0Var.setTitle(K0());
            }
            if (p.b >= njVar.b && (runnable = this.V1) != null) {
                runnable.run();
                this.V1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ah2 ah2Var = this.T1;
        if (ah2Var != null) {
            ((uuc) ah2Var.b).setPaused(true);
        }
    }

    @Override
    public final void p0() {
        super.p0();
        try {
            int v0 = pqb.v0(pqb.h5, this.J0);
            if (v0 != this.W1) {
                this.W1 = v0;
                s0(v0);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void show() {
        pr1 pr1Var;
        if (wza.v(this.a, true).p().b >= this.S1.b) {
            Runnable runnable = this.V1;
            if (runnable != null) {
                runnable.run();
                this.V1 = null;
                return;
            }
            return;
        }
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
