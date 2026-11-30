package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class di3 extends a66 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final ck3 L;
    public final dk3 M;

    public di3(dk3 dk3Var, ck3 ck3Var) {
        this.M = dk3Var;
        this.L = ck3Var;
    }

    @Override
    public final int Q0() {
        ck3 ck3Var = this.L;
        if (ck3Var.s == 0 && this.M.x3() && ck3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(wh2 wh2Var, ka9 ka9Var) {
        boolean z = g11.a;
        try {
            super.a0(wh2Var, ka9Var);
        } catch (IndexOutOfBoundsException e) {
            yc4.g(e, true);
            gl.d3(new ci3(this.L, (byte) 0));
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
        ck3 ck3Var = this.L;
        if (ck3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new kk(this, ck3Var, (byte) 13));
            this.K.addListener(new ln2(this, (byte) 7));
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
    public final int n0(int r23, defpackage.wh2 r24, defpackage.ka9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.di3.n0(int, wh2, ka9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        if (this.M.x3() && i == 1) {
            super.u0(recyclerView, ka9Var, i);
            return;
        }
        c66 c66Var = new c66(recyclerView.getContext(), 0);
        c66Var.a = i;
        v0(c66Var);
    }
}
