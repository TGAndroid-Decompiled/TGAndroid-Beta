package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class mj3 extends l86 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final il3 L;
    public final jl3 M;

    public mj3(jl3 jl3Var, il3 il3Var) {
        this.M = jl3Var;
        this.L = il3Var;
    }

    @Override
    public final int Q0() {
        il3 il3Var = this.L;
        if (il3Var.s == 0 && this.M.F3() && il3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(xh2 xh2Var, oc9 oc9Var) {
        boolean z = n21.a;
        try {
            super.a0(xh2Var, oc9Var);
        } catch (IndexOutOfBoundsException e) {
            qe4.g(e, true);
            pm.h3(new lj3(this.L, (byte) 0));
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
        il3 il3Var = this.L;
        if (il3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new tl(this, il3Var, (byte) 14));
            this.K.addListener(new qf2(this, (byte) 11));
            this.K.setDuration(200L);
            this.K.setInterpolator(t43.f);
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
    public final int n0(int r23, defpackage.xh2 r24, defpackage.oc9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj3.n0(int, xh2, oc9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, oc9 oc9Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, oc9Var, i);
            return;
        }
        n86 n86Var = new n86(recyclerView.getContext(), 0);
        n86Var.a = i;
        v0(n86Var);
    }
}
