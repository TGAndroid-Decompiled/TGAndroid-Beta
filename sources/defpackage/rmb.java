package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rmb extends zy0 implements gr7 {
    public final nj O1;
    public final uh2 P1;
    public final FrameLayout Q1;
    public Runnable R1;
    public int S1;
    public lec T1;

    public rmb(Context context, vsb vsbVar, nj njVar, Runnable runnable) {
        super(context, null, false, false, vsbVar);
        this.q1 = 0.2f;
        this.R1 = runnable;
        G();
        qb9 qb9Var = this.j1;
        int i = this.s0;
        qb9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new h89(this, (byte) 20));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        o0(zsb.v0(zsb.h5, vsbVar));
        this.O1 = njVar;
        uh2 uh2Var = new uh2(context, vsbVar, (byte) 7);
        this.P1 = uh2Var;
        ((TextView) uh2Var.c).setText(ue6.a0(null, null, 2131743690, nj.j(njVar.b - f2b.v(this.a, true).p().b, oj.b).d()));
        ((TextView) uh2Var.d).setVisibility(8);
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        o51 o51Var = new o51(this.H0, getContext(), true);
        o51Var.setRoundRadius(24);
        frameLayout.addView(o51Var, rxe.t(-1, 48, 17, 20, 24, 20, 20));
        o51Var.i(ue6.M0(2131751998, null), false, true);
        o51Var.setOnClickListener(new jxa(this, (byte) 15));
        lec lecVar = this.T1;
        if (lecVar != null) {
            lecVar.O(false);
        }
    }

    @Override
    public final pb9 B0(qb9 qb9Var) {
        lec lecVar = new lec(this.j1, getContext(), this.a, 0, true, new d9b(this, (byte) 5), this.H0);
        this.T1 = lecVar;
        return lecVar;
    }

    @Override
    public final CharSequence E0() {
        uh2 uh2Var = this.P1;
        if (uh2Var == null) {
            return null;
        }
        return ((TextView) uh2Var.c).getText();
    }

    @Override
    public final void F() {
        super.F();
        kr7.f(this.a).n(this, kr7.w3);
        kr7.f(this.a).n(this, kr7.z3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == kr7.w3 || i == kr7.z3) {
            lec lecVar = this.T1;
            if (lecVar != null) {
                lecVar.O(true);
            }
            nj p = f2b.v(this.a, true).p();
            nj njVar = this.O1;
            ((TextView) this.P1.c).setText(ue6.a0(null, null, 2131743690, nj.j(njVar.b - p.b, oj.b).d()));
            vy0 vy0Var = this.k1;
            if (vy0Var != null) {
                vy0Var.setTitle(E0());
            }
            if (p.b >= njVar.b && (runnable = this.R1) != null) {
                runnable.run();
                this.R1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        uh2 uh2Var = this.P1;
        if (uh2Var != null) {
            ((fxc) uh2Var.b).setPaused(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int v0 = zsb.v0(zsb.h5, this.H0);
            if (v0 != this.S1) {
                this.S1 = v0;
                o0(v0);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void show() {
        as1 as1Var;
        if (f2b.v(this.a, true).p().b >= this.O1.b) {
            Runnable runnable = this.R1;
            if (runnable != null) {
                runnable.run();
                this.R1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof ov1) {
            ov1 ov1Var = (ov1) Q;
            if (ov1Var.W7() && (as1Var = ov1Var.a0) != null) {
                as1Var.V();
            }
        }
        super.show();
        kr7.f(this.a).b(this, kr7.w3);
        kr7.f(this.a).b(this, kr7.z3);
    }
}
