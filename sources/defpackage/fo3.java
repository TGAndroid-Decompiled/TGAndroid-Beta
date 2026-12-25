package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class fo3 extends bi6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final dq3 L;
    public final eq3 M;

    public fo3(eq3 eq3Var, dq3 dq3Var) {
        this.M = eq3Var;
        this.L = dq3Var;
    }

    @Override
    public final int Q0() {
        dq3 dq3Var = this.L;
        if (dq3Var.s == 0 && this.M.F3() && dq3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(cm2 cm2Var, so9 so9Var) {
        boolean z = e41.a;
        try {
            super.a0(cm2Var, so9Var);
        } catch (IndexOutOfBoundsException e) {
            rk4.g(e, true);
            cn.g3(new eo3(this.L, (byte) 0));
        }
    }

    @Override
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        dq3 dq3Var = this.L;
        if (dq3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new gm(this, dq3Var, (byte) 14));
            this.K.addListener(new xi2(this, (byte) 12));
            this.K.setDuration(200L);
            this.K.setInterpolator(k93.f);
            this.K.start();
        }
    }

    @Override
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.L.a.getPaddingTop();
        }
        super.g1(i, i2);
    }

    @Override
    public final int n0(int r23, defpackage.cm2 r24, defpackage.so9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo3.n0(int, cm2, so9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, so9Var, i);
            return;
        }
        di6 di6Var = new di6(recyclerView.getContext(), 0);
        di6Var.a = i;
        v0(di6Var);
    }
}
