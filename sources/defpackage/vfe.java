package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vfe extends d01 implements ax7 {
    public final uk R1;
    public final ni2 S1;
    public final FrameLayout T1;
    public Runnable U1;
    public int V1;
    public f8f W1;

    public vfe(Context context, ule uleVar, uk ukVar, Runnable runnable) {
        super(context, (e) null, false, false, uleVar);
        this.t1 = 0.2f;
        this.U1 = runnable;
        D();
        ch9 ch9Var = this.m1;
        int i = this.v0;
        ch9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new c99(this, (byte) 22));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        p0(yle.u0(yle.b5, uleVar));
        this.R1 = ukVar;
        ni2 ni2Var = new ni2(context, uleVar, (byte) 7);
        this.S1 = ni2Var;
        ((TextView) ni2Var.c).setText(fj6.a0(null, null, 2131743458, uk.j(ukVar.b - h7b.v(this.a, true).p().b, vk.b).d()));
        ((TextView) ni2Var.d).setVisibility(8);
        this.n1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        w61 w61Var = new w61(this.K0, getContext(), true);
        w61Var.setRoundRadius(24);
        frameLayout.addView(w61Var, euh.t(-1, 48, 17, 20, 24, 20, 20));
        w61Var.i(fj6.M0(2131751964, null), false, true);
        w61Var.setOnClickListener(new yka(this, (byte) 24));
        f8f f8fVar = this.W1;
        if (f8fVar != null) {
            f8fVar.O(false);
        }
    }

    @Override
    public final void C() {
        super.C();
        ex7.f(this.a).n(this, ex7.B3);
        ex7.f(this.a).n(this, ex7.E3);
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(this.m1, getContext(), this.a, 0, true, new h9b(this, (byte) 6), this.K0);
        this.W1 = f8fVar;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        ni2 ni2Var = this.S1;
        if (ni2Var == null) {
            return null;
        }
        return ((TextView) ni2Var.c).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == ex7.B3 || i == ex7.E3) {
            f8f f8fVar = this.W1;
            if (f8fVar != null) {
                f8fVar.O(true);
            }
            uk p = h7b.v(this.a, true).p();
            uk ukVar = this.R1;
            ((TextView) this.S1.c).setText(fj6.a0(null, null, 2131743458, uk.j(ukVar.b - p.b, vk.b).d()));
            a01 a01Var = this.n1;
            if (a01Var != null) {
                a01Var.setTitle(F0());
            }
            if (p.b >= ukVar.b && (runnable = this.U1) != null) {
                runnable.run();
                this.U1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ni2 ni2Var = this.S1;
        if (ni2Var != null) {
            ((btf) ni2Var.b).setPaused(true);
        }
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            int u0 = yle.u0(yle.b5, this.K0);
            if (u0 != this.V1) {
                this.V1 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void show() {
        ts1 ts1Var;
        if (h7b.v(this.a, true).p().b >= this.R1.b) {
            Runnable runnable = this.U1;
            if (runnable != null) {
                runnable.run();
                this.U1 = null;
                return;
            }
            return;
        }
        e R = LaunchActivity.R();
        if (R instanceof yv1) {
            yv1 yv1Var = (yv1) R;
            if (yv1Var.g8() && (ts1Var = yv1Var.e0) != null) {
                ts1Var.X();
            }
        }
        super.show();
        ex7.f(this.a).b(this, ex7.B3);
        ex7.f(this.a).b(this, ex7.E3);
    }
}
