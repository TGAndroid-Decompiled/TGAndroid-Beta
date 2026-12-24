package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ok3 extends cc6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final nm3 L;
    public final om3 M;

    public ok3(om3 om3Var, nm3 nm3Var) {
        this.M = om3Var;
        this.L = nm3Var;
    }

    @Override
    public final int Q0() {
        nm3 nm3Var = this.L;
        if (nm3Var.s == 0 && this.M.y3() && nm3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(yj2 yj2Var, zi9 zi9Var) {
        boolean z = l21.a;
        try {
            super.a0(yj2Var, zi9Var);
        } catch (IndexOutOfBoundsException e) {
            zf4.g(e, true);
            bm.g3(new nk3(this.L, (byte) 0));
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
        nm3 nm3Var = this.L;
        if (nm3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new fl(this, nm3Var, (byte) 14));
            this.K.addListener(new zi2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(a73.f);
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
    public final int n0(int r23, defpackage.yj2 r24, defpackage.zi9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok3.n0(int, yj2, zi9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
        if (this.M.y3() && i == 1) {
            super.u0(recyclerView, zi9Var, i);
            return;
        }
        ec6 ec6Var = new ec6(recyclerView.getContext(), 0);
        ec6Var.a = i;
        v0(ec6Var);
    }
}
