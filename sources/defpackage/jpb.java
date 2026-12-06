package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class jpb extends rz0 implements ut7 {
    public final ck O1;
    public final mi2 P1;
    public final FrameLayout Q1;
    public Runnable R1;
    public int S1;
    public hhc T1;

    public jpb(Context context, nvb nvbVar, ck ckVar, Runnable runnable) {
        super(context, null, false, false, nvbVar);
        this.q1 = 0.2f;
        this.R1 = runnable;
        F();
        ce9 ce9Var = this.j1;
        int i = this.s0;
        ce9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new ua9(this, (byte) 20));
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.j1.setItemAnimator(ee3Var);
        o0(svb.w0(svb.h5, nvbVar));
        this.O1 = ckVar;
        mi2 mi2Var = new mi2(context, nvbVar, (byte) 7);
        this.P1 = mi2Var;
        ((TextView) mi2Var.c).setText(fg6.a0(null, null, 2131743640, ck.j(ckVar.b - x4b.v(this.a, true).p().b, dk.b).d()));
        ((TextView) mi2Var.d).setVisibility(8);
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        g61 g61Var = new g61(this.H0, getContext(), true);
        g61Var.setRoundRadius(24);
        frameLayout.addView(g61Var, n0f.t(-1, 48, 17, 20, 24, 20, 20));
        g61Var.i(fg6.M0(2131751999, null), false, true);
        g61Var.setOnClickListener(new mya(this, (byte) 16));
        hhc hhcVar = this.T1;
        if (hhcVar != null) {
            hhcVar.O(false);
        }
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.a, 0, true, new x6b(this, (byte) 6), this.H0);
        this.T1 = hhcVar;
        return hhcVar;
    }

    @Override
    public final void E() {
        super.E();
        yt7.f(this.a).n(this, yt7.y3);
        yt7.f(this.a).n(this, yt7.B3);
    }

    @Override
    public final CharSequence E0() {
        mi2 mi2Var = this.P1;
        if (mi2Var == null) {
            return null;
        }
        return ((TextView) mi2Var.c).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == yt7.y3 || i == yt7.B3) {
            hhc hhcVar = this.T1;
            if (hhcVar != null) {
                hhcVar.O(true);
            }
            ck p = x4b.v(this.a, true).p();
            ck ckVar = this.O1;
            ((TextView) this.P1.c).setText(fg6.a0(null, null, 2131743640, ck.j(ckVar.b - p.b, dk.b).d()));
            nz0 nz0Var = this.k1;
            if (nz0Var != null) {
                nz0Var.setTitle(E0());
            }
            if (p.b >= ckVar.b && (runnable = this.R1) != null) {
                runnable.run();
                this.R1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        mi2 mi2Var = this.P1;
        if (mi2Var != null) {
            ((c0d) mi2Var.b).setPaused(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int w0 = svb.w0(svb.h5, this.H0);
            if (w0 != this.S1) {
                this.S1 = w0;
                o0(w0);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void show() {
        ts1 ts1Var;
        if (x4b.v(this.a, true).p().b >= this.O1.b) {
            Runnable runnable = this.R1;
            if (runnable != null) {
                runnable.run();
                this.R1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            gw1 gw1Var = (gw1) Q;
            if (gw1Var.X7() && (ts1Var = gw1Var.a0) != null) {
                ts1Var.V();
            }
        }
        super.show();
        yt7.f(this.a).b(this, yt7.y3);
        yt7.f(this.a).b(this, yt7.B3);
    }
}
