package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class fqb extends wz0 implements zu7 {
    public final ik O1;
    public final qi2 P1;
    public final FrameLayout Q1;
    public Runnable R1;
    public int S1;
    public bic T1;

    public fqb(Context context, iwb iwbVar, ik ikVar, Runnable runnable) {
        super(context, null, false, false, iwbVar);
        this.q1 = 0.2f;
        this.R1 = runnable;
        G();
        hf9 hf9Var = this.j1;
        int i = this.s0;
        hf9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new lb9(this, (byte) 21));
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.j1.setItemAnimator(je3Var);
        o0(nwb.w0(nwb.h5, iwbVar));
        this.O1 = ikVar;
        qi2 qi2Var = new qi2(context, iwbVar, (byte) 7);
        this.P1 = qi2Var;
        ((TextView) qi2Var.c).setText(kh6.a0(null, null, 2131743631, ik.j(ikVar.b - s5b.v(this.a, true).p().b, jk.b).d()));
        ((TextView) qi2Var.d).setVisibility(8);
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        l61 l61Var = new l61(this.H0, getContext(), true);
        l61Var.setRoundRadius(24);
        frameLayout.addView(l61Var, k1f.t(-1, 48, 17, 20, 24, 20, 20));
        l61Var.i(kh6.M0(2131751999, null), false, true);
        l61Var.setOnClickListener(new lra(this, (byte) 19));
        bic bicVar = this.T1;
        if (bicVar != null) {
            bicVar.O(false);
        }
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(this.j1, getContext(), this.a, 0, true, new u7b(this, (byte) 6), this.H0);
        this.T1 = bicVar;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        qi2 qi2Var = this.P1;
        if (qi2Var == null) {
            return null;
        }
        return ((TextView) qi2Var.c).getText();
    }

    @Override
    public final void F() {
        super.F();
        dv7.f(this.a).n(this, dv7.y3);
        dv7.f(this.a).n(this, dv7.B3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == dv7.y3 || i == dv7.B3) {
            bic bicVar = this.T1;
            if (bicVar != null) {
                bicVar.O(true);
            }
            ik p = s5b.v(this.a, true).p();
            ik ikVar = this.O1;
            ((TextView) this.P1.c).setText(kh6.a0(null, null, 2131743631, ik.j(ikVar.b - p.b, jk.b).d()));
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
        qi2 qi2Var = this.P1;
        if (qi2Var != null) {
            ((v0d) qi2Var.b).setPaused(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int w0 = nwb.w0(nwb.h5, this.H0);
            if (w0 != this.S1) {
                this.S1 = w0;
                o0(w0);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void show() {
        ys1 ys1Var;
        if (s5b.v(this.a, true).p().b >= this.O1.b) {
            Runnable runnable = this.R1;
            if (runnable != null) {
                runnable.run();
                this.R1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof kw1) {
            kw1 kw1Var = (kw1) Q;
            if (kw1Var.X7() && (ys1Var = kw1Var.a0) != null) {
                ys1Var.V();
            }
        }
        super.show();
        dv7.f(this.a).b(this, dv7.y3);
        dv7.f(this.a).b(this, dv7.B3);
    }
}
