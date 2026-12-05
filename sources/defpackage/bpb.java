package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class bpb extends mz0 implements nt7 {
    public final wj O1;
    public final hi2 P1;
    public final FrameLayout Q1;
    public Runnable R1;
    public int S1;
    public ahc T1;

    public bpb(Context context, hvb hvbVar, wj wjVar, Runnable runnable) {
        super(context, null, false, false, hvbVar);
        this.q1 = 0.2f;
        this.R1 = runnable;
        F();
        td9 td9Var = this.j1;
        int i = this.s0;
        td9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new la9(this, (byte) 20));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        o0(lvb.v0(lvb.h5, hvbVar));
        this.O1 = wjVar;
        hi2 hi2Var = new hi2(context, hvbVar, (byte) 7);
        this.P1 = hi2Var;
        ((TextView) hi2Var.c).setText(ag6.a0(null, null, 2131743639, wj.j(wjVar.b - o4b.v(this.a, true).p().b, xj.b).d()));
        ((TextView) hi2Var.d).setVisibility(8);
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        b61 b61Var = new b61(this.H0, getContext(), true);
        b61Var.setRoundRadius(24);
        frameLayout.addView(b61Var, j0f.t(-1, 48, 17, 20, 24, 20, 20));
        b61Var.i(ag6.M0(2131751998, null), false, true);
        b61Var.setOnClickListener(new dya(this, (byte) 16));
        ahc ahcVar = this.T1;
        if (ahcVar != null) {
            ahcVar.O(false);
        }
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.a, 0, true, new o6b(this, (byte) 6), this.H0);
        this.T1 = ahcVar;
        return ahcVar;
    }

    @Override
    public final void E() {
        super.E();
        rt7.f(this.a).n(this, rt7.y3);
        rt7.f(this.a).n(this, rt7.B3);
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
        if (i == rt7.y3 || i == rt7.B3) {
            ahc ahcVar = this.T1;
            if (ahcVar != null) {
                ahcVar.O(true);
            }
            wj p = o4b.v(this.a, true).p();
            wj wjVar = this.O1;
            ((TextView) this.P1.c).setText(ag6.a0(null, null, 2131743639, wj.j(wjVar.b - p.b, xj.b).d()));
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
        hi2 hi2Var = this.P1;
        if (hi2Var != null) {
            ((vzc) hi2Var.b).setPaused(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int v0 = lvb.v0(lvb.h5, this.H0);
            if (v0 != this.S1) {
                this.S1 = v0;
                o0(v0);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void show() {
        ns1 ns1Var;
        if (o4b.v(this.a, true).p().b >= this.O1.b) {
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
        rt7.f(this.a).b(this, rt7.y3);
        rt7.f(this.a).b(this, rt7.B3);
    }
}
