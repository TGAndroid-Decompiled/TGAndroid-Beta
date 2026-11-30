package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class gi3 extends e76 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final fk3 L;
    public final gk3 M;

    public gi3(gk3 gk3Var, fk3 fk3Var) {
        this.M = gk3Var;
        this.L = fk3Var;
    }

    @Override
    public final int Q0() {
        fk3 fk3Var = this.L;
        if (fk3Var.s == 0 && this.M.x3() && fk3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(xh2 xh2Var, rb9 rb9Var) {
        boolean z = g11.a;
        try {
            super.a0(xh2Var, rb9Var);
        } catch (IndexOutOfBoundsException e) {
            ed4.g(e, true);
            hl.d3(new fi3(this.L, (byte) 0));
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
        fk3 fk3Var = this.L;
        if (fk3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new lk(this, fk3Var, (byte) 13));
            this.K.addListener(new mn2(this, (byte) 7));
            this.K.setDuration(200L);
            this.K.setInterpolator(v43.f);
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
    public final int n0(int r23, defpackage.xh2 r24, defpackage.rb9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gi3.n0(int, xh2, rb9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        if (this.M.x3() && i == 1) {
            super.u0(recyclerView, rb9Var, i);
            return;
        }
        g76 g76Var = new g76(recyclerView.getContext(), 0);
        g76Var.a = i;
        v0(g76Var);
    }
}
