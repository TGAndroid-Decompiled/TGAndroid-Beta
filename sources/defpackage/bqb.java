package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class bqb extends wz0 implements nu7 {
    public final hk O1;
    public final qi2 P1;
    public final FrameLayout Q1;
    public Runnable R1;
    public int S1;
    public rhc T1;

    public bqb(Context context, ewb ewbVar, hk hkVar, Runnable runnable) {
        super(context, null, false, false, ewbVar);
        this.q1 = 0.2f;
        this.R1 = runnable;
        F();
        ye9 ye9Var = this.j1;
        int i = this.s0;
        ye9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new cb9(this, (byte) 21));
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        this.j1.setItemAnimator(he3Var);
        o0(jwb.w0(jwb.h5, ewbVar));
        this.O1 = hkVar;
        qi2 qi2Var = new qi2(context, ewbVar, (byte) 7);
        this.P1 = qi2Var;
        ((TextView) qi2Var.c).setText(jh6.a0(null, null, 2131743617, hk.j(hkVar.b - o5b.v(this.a, true).p().b, ik.b).d()));
        ((TextView) qi2Var.d).setVisibility(8);
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        l61 l61Var = new l61(this.H0, getContext(), true);
        l61Var.setRoundRadius(24);
        frameLayout.addView(l61Var, b1f.t(-1, 48, 17, 20, 24, 20, 20));
        l61Var.i(jh6.M0(2131752000, null), false, true);
        l61Var.setOnClickListener(new opa(this, (byte) 21));
        rhc rhcVar = this.T1;
        if (rhcVar != null) {
            rhcVar.O(false);
        }
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.a, 0, true, new p7b(this, (byte) 6), this.H0);
        this.T1 = rhcVar;
        return rhcVar;
    }

    @Override
    public final void E() {
        super.E();
        ru7.f(this.a).n(this, ru7.y3);
        ru7.f(this.a).n(this, ru7.B3);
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
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == ru7.y3 || i == ru7.B3) {
            rhc rhcVar = this.T1;
            if (rhcVar != null) {
                rhcVar.O(true);
            }
            hk p = o5b.v(this.a, true).p();
            hk hkVar = this.O1;
            ((TextView) this.P1.c).setText(jh6.a0(null, null, 2131743617, hk.j(hkVar.b - p.b, ik.b).d()));
            sz0 sz0Var = this.k1;
            if (sz0Var != null) {
                sz0Var.setTitle(E0());
            }
            if (p.b >= hkVar.b && (runnable = this.R1) != null) {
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
            ((m0d) qi2Var.b).setPaused(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int w0 = jwb.w0(jwb.h5, this.H0);
            if (w0 != this.S1) {
                this.S1 = w0;
                o0(w0);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void show() {
        ws1 ws1Var;
        if (o5b.v(this.a, true).p().b >= this.O1.b) {
            Runnable runnable = this.R1;
            if (runnable != null) {
                runnable.run();
                this.R1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof hw1) {
            hw1 hw1Var = (hw1) Q;
            if (hw1Var.Y7() && (ws1Var = hw1Var.a0) != null) {
                ws1Var.V();
            }
        }
        super.show();
        ru7.f(this.a).b(this, ru7.y3);
        ru7.f(this.a).b(this, ru7.B3);
    }
}
