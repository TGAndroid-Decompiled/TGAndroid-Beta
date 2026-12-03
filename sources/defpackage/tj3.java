package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class tj3 extends w86 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final rl3 L;
    public final sl3 M;

    public tj3(sl3 sl3Var, rl3 rl3Var) {
        this.M = sl3Var;
        this.L = rl3Var;
    }

    @Override
    public final int Q0() {
        rl3 rl3Var = this.L;
        if (rl3Var.s == 0 && this.M.y3() && rl3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(ej2 ej2Var, md9 md9Var) {
        boolean z = e21.a;
        try {
            super.a0(ej2Var, md9Var);
        } catch (IndexOutOfBoundsException e) {
            ve4.g(e, true);
            pl.e3(new sj3(this.L, (byte) 0));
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
        rl3 rl3Var = this.L;
        if (rl3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new tk(this, rl3Var, (byte) 14));
            this.K.addListener(new fi2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(k63.f);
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
    public final int n0(int r23, defpackage.ej2 r24, defpackage.md9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj3.n0(int, ej2, md9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        if (this.M.y3() && i == 1) {
            super.u0(recyclerView, md9Var, i);
            return;
        }
        y86 y86Var = new y86(recyclerView.getContext(), 0);
        y86Var.a = i;
        v0(y86Var);
    }
}
