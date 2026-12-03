package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class nnb extends lz0 implements zr7 {
    public final vj O1;
    public final hi2 P1;
    public final FrameLayout Q1;
    public Runnable R1;
    public int S1;
    public kfc T1;

    public nnb(Context context, rtb rtbVar, vj vjVar, Runnable runnable) {
        super(context, null, false, false, rtbVar);
        this.q1 = 0.2f;
        this.R1 = runnable;
        F();
        lc9 lc9Var = this.j1;
        int i = this.s0;
        lc9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new c99(this, (byte) 20));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        o0(wtb.v0(wtb.h5, rtbVar));
        this.O1 = vjVar;
        hi2 hi2Var = new hi2(context, rtbVar, (byte) 7);
        this.P1 = hi2Var;
        ((TextView) hi2Var.c).setText(of6.a0(null, null, 2131743684, vj.j(vjVar.b - b3b.v(this.a, true).p().b, wj.b).d()));
        ((TextView) hi2Var.d).setVisibility(8);
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        a61 a61Var = new a61(this.H0, getContext(), true);
        a61Var.setRoundRadius(24);
        frameLayout.addView(a61Var, sye.t(-1, 48, 17, 20, 24, 20, 20));
        a61Var.i(of6.M0(2131751998, null), false, true);
        a61Var.setOnClickListener(new fya(this, (byte) 15));
        kfc kfcVar = this.T1;
        if (kfcVar != null) {
            kfcVar.O(false);
        }
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(this.j1, getContext(), this.a, 0, true, new z9b(this, (byte) 5), this.H0);
        this.T1 = kfcVar;
        return kfcVar;
    }

    @Override
    public final void E() {
        super.E();
        ds7.f(this.a).n(this, ds7.w3);
        ds7.f(this.a).n(this, ds7.z3);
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
        if (i == ds7.w3 || i == ds7.z3) {
            kfc kfcVar = this.T1;
            if (kfcVar != null) {
                kfcVar.O(true);
            }
            vj p = b3b.v(this.a, true).p();
            vj vjVar = this.O1;
            ((TextView) this.P1.c).setText(of6.a0(null, null, 2131743684, vj.j(vjVar.b - p.b, wj.b).d()));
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
            ((eyc) hi2Var.b).setPaused(true);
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
            ue4.g(e, true);
        }
    }

    @Override
    public final void show() {
        ns1 ns1Var;
        if (b3b.v(this.a, true).p().b >= this.O1.b) {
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
        ds7.f(this.a).b(this, ds7.w3);
        ds7.f(this.a).b(this, ds7.z3);
    }
}
