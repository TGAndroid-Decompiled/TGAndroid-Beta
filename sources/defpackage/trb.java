package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class trb extends wz0 implements nv7 {
    public final ik O1;
    public final cj2 P1;
    public final FrameLayout Q1;
    public Runnable R1;
    public int S1;
    public rjc T1;

    public trb(Context context, yxb yxbVar, ik ikVar, Runnable runnable) {
        super(context, null, false, false, yxbVar);
        this.q1 = 0.2f;
        this.R1 = runnable;
        G();
        dg9 dg9Var = this.j1;
        int i = this.s0;
        dg9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new gc9(this, (byte) 21));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        o0(cyb.u0(cyb.b5, yxbVar));
        this.O1 = ikVar;
        cj2 cj2Var = new cj2(context, yxbVar, (byte) 7);
        this.P1 = cj2Var;
        ((TextView) cj2Var.c).setText(hi6.a0(null, null, 2131743601, ik.j(ikVar.b - d7b.v(this.a, true).p().b, jk.b).d()));
        ((TextView) cj2Var.d).setVisibility(8);
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        o61 o61Var = new o61(this.H0, getContext(), true);
        o61Var.setRoundRadius(24);
        frameLayout.addView(o61Var, h3f.t(-1, 48, 17, 20, 24, 20, 20));
        o61Var.i(hi6.M0(2131752000, null), false, true);
        o61Var.setOnClickListener(new mra(this, (byte) 20));
        rjc rjcVar = this.T1;
        if (rjcVar != null) {
            rjcVar.O(false);
        }
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(this.j1, getContext(), this.a, 0, true, new f9b(this, (byte) 6), this.H0);
        this.T1 = rjcVar;
        return rjcVar;
    }

    @Override
    public final CharSequence E0() {
        cj2 cj2Var = this.P1;
        if (cj2Var == null) {
            return null;
        }
        return ((TextView) cj2Var.c).getText();
    }

    @Override
    public final void F() {
        super.F();
        rv7.f(this.a).n(this, rv7.y3);
        rv7.f(this.a).n(this, rv7.B3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == rv7.y3 || i == rv7.B3) {
            rjc rjcVar = this.T1;
            if (rjcVar != null) {
                rjcVar.O(true);
            }
            ik p = d7b.v(this.a, true).p();
            ik ikVar = this.O1;
            ((TextView) this.P1.c).setText(hi6.a0(null, null, 2131743601, ik.j(ikVar.b - p.b, jk.b).d()));
            sz0 sz0Var = this.k1;
            if (sz0Var != null) {
                sz0Var.setTitle(E0());
            }
            if (p.b >= ikVar.b && (runnable = this.R1) != null) {
                runnable.run();
                this.R1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        cj2 cj2Var = this.P1;
        if (cj2Var != null) {
            ((o2d) cj2Var.b).setPaused(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int u0 = cyb.u0(cyb.b5, this.H0);
            if (u0 != this.S1) {
                this.S1 = u0;
                o0(u0);
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void show() {
        ws1 ws1Var;
        if (d7b.v(this.a, true).p().b >= this.O1.b) {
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
            if (gw1Var.U7() && (ws1Var = gw1Var.a0) != null) {
                ws1Var.V();
            }
        }
        super.show();
        rv7.f(this.a).b(this, rv7.y3);
        rv7.f(this.a).b(this, rv7.B3);
    }
}
