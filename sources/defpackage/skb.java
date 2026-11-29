package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class skb extends nz0 implements kp7 {
    public final ok S1;
    public final zh2 T1;
    public final FrameLayout U1;
    public Runnable V1;
    public int W1;
    public ncc X1;

    public skb(Context context, wqb wqbVar, ok okVar, Runnable runnable) {
        super(context, null, false, false, wqbVar);
        this.u1 = 0.2f;
        this.V1 = runnable;
        J();
        u99 u99Var = this.n1;
        int i = this.u0;
        u99Var.setPadding(i, 0, i, 0);
        this.n1.setOnItemClickListener(new u59(this, (byte) 21));
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.n1.setItemAnimator(hd3Var);
        t0(brb.v0(brb.h5, wqbVar));
        this.S1 = okVar;
        zh2 zh2Var = new zh2(context, wqbVar, (byte) 7);
        this.T1 = zh2Var;
        ((TextView) zh2Var.c).setText(nd6.a0(null, null, 2131743666, ok.j(okVar.b - e0b.v(this.a, true).p().b, pk.b).d()));
        ((TextView) zh2Var.d).setVisibility(8);
        this.o1.setTitle(K0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        c61 c61Var = new c61(this.J0, getContext(), true);
        c61Var.setRoundRadius(24);
        frameLayout.addView(c61Var, dve.t(-1, 48, 17, 20, 24, 20, 20));
        c61Var.i(nd6.M0(2131751974, null), false, true);
        c61Var.setOnClickListener(new ama(this, (byte) 18));
        ncc nccVar = this.X1;
        if (nccVar != null) {
            nccVar.O(false);
        }
    }

    @Override
    public final void H() {
        super.H();
        op7.f(this.a).n(this, op7.w3);
        op7.f(this.a).n(this, op7.z3);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.a, 0, true, new jbb(this, (byte) 4), this.J0);
        this.X1 = nccVar;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        zh2 zh2Var = this.T1;
        if (zh2Var == null) {
            return null;
        }
        return ((TextView) zh2Var.c).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == op7.w3 || i == op7.z3) {
            ncc nccVar = this.X1;
            if (nccVar != null) {
                nccVar.O(true);
            }
            ok p = e0b.v(this.a, true).p();
            ok okVar = this.S1;
            ((TextView) this.T1.c).setText(nd6.a0(null, null, 2131743666, ok.j(okVar.b - p.b, pk.b).d()));
            jz0 jz0Var = this.o1;
            if (jz0Var != null) {
                jz0Var.setTitle(K0());
            }
            if (p.b >= okVar.b && (runnable = this.V1) != null) {
                runnable.run();
                this.V1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        zh2 zh2Var = this.T1;
        if (zh2Var != null) {
            ((evc) zh2Var.b).setPaused(true);
        }
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            int v0 = brb.v0(brb.h5, this.J0);
            if (v0 != this.W1) {
                this.W1 = v0;
                t0(v0);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void show() {
        ns1 ns1Var;
        if (e0b.v(this.a, true).p().b >= this.S1.b) {
            Runnable runnable = this.V1;
            if (runnable != null) {
                runnable.run();
                this.V1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof zv1) {
            zv1 zv1Var = (zv1) Q;
            if (zv1Var.Y7() && (ns1Var = zv1Var.a0) != null) {
                ns1Var.U();
            }
        }
        super.show();
        op7.f(this.a).b(this, op7.w3);
        op7.f(this.a).b(this, op7.z3);
    }
}
