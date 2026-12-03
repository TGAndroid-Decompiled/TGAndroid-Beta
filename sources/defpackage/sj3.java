package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class sj3 extends u86 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final ql3 L;
    public final rl3 M;

    public sj3(rl3 rl3Var, ql3 ql3Var) {
        this.M = rl3Var;
        this.L = ql3Var;
    }

    @Override
    public final int Q0() {
        ql3 ql3Var = this.L;
        if (ql3Var.s == 0 && this.M.y3() && ql3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(dj2 dj2Var, ld9 ld9Var) {
        boolean z = d21.a;
        try {
            super.a0(dj2Var, ld9Var);
        } catch (IndexOutOfBoundsException e) {
            ue4.g(e, true);
            ol.d3(new rj3(this.L, (byte) 0));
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
        ql3 ql3Var = this.L;
        if (ql3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new sk(this, ql3Var, (byte) 14));
            this.K.addListener(new ei2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(j63.f);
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
    public final int n0(int r23, defpackage.dj2 r24, defpackage.ld9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj3.n0(int, dj2, ld9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
        if (this.M.y3() && i == 1) {
            super.u0(recyclerView, ld9Var, i);
            return;
        }
        w86 w86Var = new w86(recyclerView.getContext(), 0);
        w86Var.a = i;
        v0(w86Var);
    }
}
