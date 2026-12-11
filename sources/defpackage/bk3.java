package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class bk3 extends pa6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final zl3 L;
    public final am3 M;

    public bk3(am3 am3Var, zl3 zl3Var) {
        this.M = am3Var;
        this.L = zl3Var;
    }

    @Override
    public final int Q0() {
        zl3 zl3Var = this.L;
        if (zl3Var.s == 0 && this.M.y3() && zl3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(mj2 mj2Var, wf9 wf9Var) {
        boolean z = o21.a;
        try {
            super.a0(mj2Var, wf9Var);
        } catch (IndexOutOfBoundsException e) {
            lf4.g(e, true);
            am.f3(new ak3(this.L, (byte) 0));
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
        zl3 zl3Var = this.L;
        if (zl3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new el(this, zl3Var, (byte) 14));
            this.K.addListener(new ni2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(r63.f);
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
    public final int n0(int r23, defpackage.mj2 r24, defpackage.wf9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk3.n0(int, mj2, wf9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
        if (this.M.y3() && i == 1) {
            super.u0(recyclerView, wf9Var, i);
            return;
        }
        ra6 ra6Var = new ra6(recyclerView.getContext(), 0);
        ra6Var.a = i;
        v0(ra6Var);
    }
}
