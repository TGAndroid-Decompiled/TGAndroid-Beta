package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class gub extends sz0 implements tw7 {
    public final ik O1;
    public final cj2 P1;
    public final FrameLayout Q1;
    public Runnable R1;
    public int S1;
    public jmc T1;

    public gub(Context context, k0c k0cVar, ik ikVar, Runnable runnable) {
        super(context, (e) null, false, false, k0cVar);
        this.q1 = 0.2f;
        this.R1 = runnable;
        F();
        bi9 bi9Var = this.j1;
        int i = this.s0;
        bi9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new fe9(this, (byte) 21));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.j1.setItemAnimator(qe3Var);
        p0(p0c.u0(p0c.b5, k0cVar));
        this.O1 = ikVar;
        cj2 cj2Var = new cj2(context, k0cVar, (byte) 7);
        this.P1 = cj2Var;
        ((TextView) cj2Var.c).setText(wi6.a0(null, null, 2131743520, ik.j(ikVar.b - a9b.v(this.a, true).p().b, jk.b).d()));
        ((TextView) cj2Var.d).setVisibility(8);
        this.k1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        l61 l61Var = new l61(this.H0, getContext(), true);
        l61Var.setRoundRadius(24);
        frameLayout.addView(l61Var, o6f.t(-1, 48, 17, 20, 24, 20, 20));
        l61Var.i(wi6.M0(2131751997, null), false, true);
        l61Var.setOnClickListener(new wsa(this, (byte) 22));
        jmc jmcVar = this.T1;
        if (jmcVar != null) {
            jmcVar.O(false);
        }
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.a, 0, true, new bbb(this, (byte) 6), this.H0);
        this.T1 = jmcVar;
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
        cj2 cj2Var = this.P1;
        if (cj2Var == null) {
            return null;
        }
        return ((TextView) cj2Var.c).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == xw7.B3 || i == xw7.E3) {
            jmc jmcVar = this.T1;
            if (jmcVar != null) {
                jmcVar.O(true);
            }
            ik p = a9b.v(this.a, true).p();
            ik ikVar = this.O1;
            ((TextView) this.P1.c).setText(wi6.a0(null, null, 2131743520, ik.j(ikVar.b - p.b, jk.b).d()));
            oz0 oz0Var = this.k1;
            if (oz0Var != null) {
                oz0Var.setTitle(F0());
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
            ((y5d) cj2Var.b).setPaused(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int u0 = p0c.u0(p0c.b5, this.H0);
            if (u0 != this.S1) {
                this.S1 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void show() {
        ps1 ps1Var;
        if (a9b.v(this.a, true).p().b >= this.O1.b) {
            Runnable runnable = this.R1;
            if (runnable != null) {
                runnable.run();
                this.R1 = null;
                return;
            }
            return;
        }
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
