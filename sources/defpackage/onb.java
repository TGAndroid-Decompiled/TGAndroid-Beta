package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class onb extends mz0 implements as7 {
    public final wj O1;
    public final ii2 P1;
    public final FrameLayout Q1;
    public Runnable R1;
    public int S1;
    public lfc T1;

    public onb(Context context, stb stbVar, wj wjVar, Runnable runnable) {
        super(context, null, false, false, stbVar);
        this.q1 = 0.2f;
        this.R1 = runnable;
        F();
        mc9 mc9Var = this.j1;
        int i = this.s0;
        mc9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new d99(this, (byte) 20));
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        this.j1.setItemAnimator(zd3Var);
        o0(wtb.v0(wtb.h5, stbVar));
        this.O1 = wjVar;
        ii2 ii2Var = new ii2(context, stbVar, (byte) 7);
        this.P1 = ii2Var;
        ((TextView) ii2Var.c).setText(qf6.a0(null, null, 2131743682, wj.j(wjVar.b - c3b.v(this.a, true).p().b, xj.b).d()));
        ((TextView) ii2Var.d).setVisibility(8);
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        b61 b61Var = new b61(this.H0, getContext(), true);
        b61Var.setRoundRadius(24);
        frameLayout.addView(b61Var, sye.t(-1, 48, 17, 20, 24, 20, 20));
        b61Var.i(qf6.M0(2131751998, null), false, true);
        b61Var.setOnClickListener(new gya(this, (byte) 15));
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
        ii2 ii2Var = this.P1;
        if (ii2Var == null) {
            return null;
        }
        return ((TextView) ii2Var.c).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == es7.w3 || i == es7.z3) {
            lfc lfcVar = this.T1;
            if (lfcVar != null) {
                lfcVar.O(true);
            }
            wj p = c3b.v(this.a, true).p();
            wj wjVar = this.O1;
            ((TextView) this.P1.c).setText(qf6.a0(null, null, 2131743682, wj.j(wjVar.b - p.b, xj.b).d()));
            iz0 iz0Var = this.k1;
            if (iz0Var != null) {
                iz0Var.setTitle(E0());
            }
            if (p.b >= wjVar.b && (runnable = this.R1) != null) {
                runnable.run();
                this.R1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ii2 ii2Var = this.P1;
        if (ii2Var != null) {
            ((fyc) ii2Var.b).setPaused(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int v0 = wtb.v0(wtb.h5, this.H0);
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
        os1 os1Var;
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
        if (Q instanceof cw1) {
            cw1 cw1Var = (cw1) Q;
            if (cw1Var.X7() && (os1Var = cw1Var.a0) != null) {
                os1Var.V();
            }
        }
        super.show();
        es7.f(this.a).b(this, es7.w3);
        es7.f(this.a).b(this, es7.z3);
    }
}
