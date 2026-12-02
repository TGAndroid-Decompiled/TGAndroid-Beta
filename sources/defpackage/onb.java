package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class onb extends lz0 implements as7 {
    public final vj O1;
    public final hi2 P1;
    public final FrameLayout Q1;
    public Runnable R1;
    public int S1;
    public lfc T1;

    public onb(Context context, stb stbVar, vj vjVar, Runnable runnable) {
        super(context, null, false, false, stbVar);
        this.q1 = 0.2f;
        this.R1 = runnable;
        F();
        mc9 mc9Var = this.j1;
        int i = this.s0;
        mc9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new d99(this, (byte) 20));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        o0(xtb.v0(xtb.h5, stbVar));
        this.O1 = vjVar;
        hi2 hi2Var = new hi2(context, stbVar, (byte) 7);
        this.P1 = hi2Var;
        ((TextView) hi2Var.c).setText(pf6.a0(null, null, 2131743684, vj.j(vjVar.b - c3b.v(this.a, true).p().b, wj.b).d()));
        ((TextView) hi2Var.d).setVisibility(8);
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        a61 a61Var = new a61(this.H0, getContext(), true);
        a61Var.setRoundRadius(24);
        frameLayout.addView(a61Var, tye.t(-1, 48, 17, 20, 24, 20, 20));
        a61Var.i(pf6.M0(2131751998, null), false, true);
        a61Var.setOnClickListener(new gya(this, (byte) 15));
        lfc lfcVar = this.T1;
        if (lfcVar != null) {
            lfcVar.O(false);
        }
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, true, new aab(this, (byte) 5), this.H0);
        this.T1 = lfcVar;
        return lfcVar;
    }

    @Override
    public final void E() {
        super.E();
        es7.f(this.a).n(this, es7.w3);
        es7.f(this.a).n(this, es7.z3);
    }

    @Override
    public final CharSequence E0() {
        hi2 hi2Var = this.P1;
        if (hi2Var == null) {
            return null;
        }
        return ((TextView) hi2Var.c).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == es7.w3 || i == es7.z3) {
            lfc lfcVar = this.T1;
            if (lfcVar != null) {
                lfcVar.O(true);
            }
            vj p = c3b.v(this.a, true).p();
            vj vjVar = this.O1;
            ((TextView) this.P1.c).setText(pf6.a0(null, null, 2131743684, vj.j(vjVar.b - p.b, wj.b).d()));
            hz0 hz0Var = this.k1;
            if (hz0Var != null) {
                hz0Var.setTitle(E0());
            }
            if (p.b >= vjVar.b && (runnable = this.R1) != null) {
                runnable.run();
                this.R1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        hi2 hi2Var = this.P1;
        if (hi2Var != null) {
            ((fyc) hi2Var.b).setPaused(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int v0 = xtb.v0(xtb.h5, this.H0);
            if (v0 != this.S1) {
                this.S1 = v0;
                o0(v0);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void show() {
        ns1 ns1Var;
        if (c3b.v(this.a, true).p().b >= this.O1.b) {
            Runnable runnable = this.R1;
            if (runnable != null) {
                runnable.run();
                this.R1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof bw1) {
            bw1 bw1Var = (bw1) Q;
            if (bw1Var.X7() && (ns1Var = bw1Var.a0) != null) {
                ns1Var.V();
            }
        }
        super.show();
        es7.f(this.a).b(this, es7.w3);
        es7.f(this.a).b(this, es7.z3);
    }
}
