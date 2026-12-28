package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class cl3 extends tb6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final ym3 L;
    public final zm3 M;

    public cl3(zm3 zm3Var, ym3 ym3Var) {
        this.M = zm3Var;
        this.L = ym3Var;
    }

    @Override
    public final int Q0() {
        ym3 ym3Var = this.L;
        if (ym3Var.s == 0 && this.M.F3() && ym3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(ij2 ij2Var, hg9 hg9Var) {
        boolean z = y21.a;
        try {
            super.a0(ij2Var, hg9Var);
        } catch (IndexOutOfBoundsException e) {
            tg4.g(e, true);
            nm.h3(new bl3(this.L, (byte) 0));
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
        ym3 ym3Var = this.L;
        if (ym3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new rl(this, ym3Var, (byte) 14));
            this.K.addListener(new ch2(this, (byte) 11));
            this.K.setDuration(200L);
            this.K.setInterpolator(h63.f);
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
    public final int n0(int r23, defpackage.ij2 r24, defpackage.hg9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl3.n0(int, ij2, hg9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, hg9 hg9Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, hg9Var, i);
            return;
        }
        vb6 vb6Var = new vb6(recyclerView.getContext(), 0);
        vb6Var.a = i;
        v0(vb6Var);
    }
}
