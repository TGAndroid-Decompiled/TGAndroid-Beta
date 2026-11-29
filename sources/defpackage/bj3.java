package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class bj3 extends v66 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final al3 L;
    public final bl3 M;

    public bj3(bl3 bl3Var, al3 al3Var) {
        this.M = bl3Var;
        this.L = al3Var;
    }

    @Override
    public final int Q0() {
        al3 al3Var = this.L;
        if (al3Var.s == 0 && this.M.y3() && al3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(vi2 vi2Var, ua9 ua9Var) {
        boolean z = f21.a;
        try {
            super.a0(vi2Var, ua9Var);
        } catch (IndexOutOfBoundsException e) {
            fd4.g(e, true);
            hm.c3(new aj3(this.L, (byte) 0));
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
        al3 al3Var = this.L;
        if (al3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new ll(this, al3Var, (byte) 13));
            this.K.addListener(new wh2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(r53.f);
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
    public final int n0(int r23, defpackage.vi2 r24, defpackage.ua9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bj3.n0(int, vi2, ua9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        if (this.M.y3() && i == 1) {
            super.u0(recyclerView, ua9Var, i);
            return;
        }
        x66 x66Var = new x66(recyclerView.getContext(), 0);
        x66Var.a = i;
        v0(x66Var);
    }
}
