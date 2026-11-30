package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class plb extends oy0 implements hq7 {
    public final oj S1;
    public final bh2 T1;
    public final FrameLayout U1;
    public Runnable V1;
    public int W1;
    public jdc X1;

    public plb(Context context, trb trbVar, oj ojVar, Runnable runnable) {
        super(context, null, false, false, trbVar);
        this.u1 = 0.2f;
        this.V1 = runnable;
        J();
        ra9 ra9Var = this.n1;
        int i = this.u0;
        ra9Var.setPadding(i, 0, i, 0);
        this.n1.setOnItemClickListener(new h79(this, (byte) 20));
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.n1.setItemAnimator(lc3Var);
        t0(xrb.v0(xrb.h5, trbVar));
        this.S1 = ojVar;
        bh2 bh2Var = new bh2(context, trbVar, (byte) 7);
        this.T1 = bh2Var;
        ((TextView) bh2Var.c).setText(xd6.a0(null, null, 2131743690, oj.j(ojVar.b - e1b.v(this.a, true).p().b, pj.b).d()));
        ((TextView) bh2Var.d).setVisibility(8);
        this.o1.setTitle(K0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        d51 d51Var = new d51(this.J0, getContext(), true);
        d51Var.setRoundRadius(24);
        frameLayout.addView(d51Var, rwe.t(-1, 48, 17, 20, 24, 20, 20));
        d51Var.i(xd6.M0(2131751998, null), false, true);
        d51Var.setOnClickListener(new iwa(this, (byte) 15));
        jdc jdcVar = this.X1;
        if (jdcVar != null) {
            jdcVar.O(false);
        }
    }

    @Override
    public final void H() {
        super.H();
        lq7.f(this.a).n(this, lq7.w3);
        lq7.f(this.a).n(this, lq7.z3);
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(this.n1, getContext(), this.a, 0, true, new b8b(this, (byte) 5), this.J0);
        this.X1 = jdcVar;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        bh2 bh2Var = this.T1;
        if (bh2Var == null) {
            return null;
        }
        return ((TextView) bh2Var.c).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == lq7.w3 || i == lq7.z3) {
            jdc jdcVar = this.X1;
            if (jdcVar != null) {
                jdcVar.O(true);
            }
            oj p = e1b.v(this.a, true).p();
            oj ojVar = this.S1;
            ((TextView) this.T1.c).setText(xd6.a0(null, null, 2131743690, oj.j(ojVar.b - p.b, pj.b).d()));
            ky0 ky0Var = this.o1;
            if (ky0Var != null) {
                ky0Var.setTitle(K0());
            }
            if (p.b >= ojVar.b && (runnable = this.V1) != null) {
                runnable.run();
                this.V1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        bh2 bh2Var = this.T1;
        if (bh2Var != null) {
            ((ewc) bh2Var.b).setPaused(true);
        }
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            int v0 = xrb.v0(xrb.h5, this.J0);
            if (v0 != this.W1) {
                this.W1 = v0;
                t0(v0);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void show() {
        pr1 pr1Var;
        if (e1b.v(this.a, true).p().b >= this.S1.b) {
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
            if (cv1Var.W7() && (pr1Var = cv1Var.a0) != null) {
                pr1Var.U();
            }
        }
        super.show();
        lq7.f(this.a).b(this, lq7.w3);
        lq7.f(this.a).b(this, lq7.z3);
    }
}
