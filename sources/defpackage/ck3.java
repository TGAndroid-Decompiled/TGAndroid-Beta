package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ck3 extends ra6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final am3 L;
    public final bm3 M;

    public ck3(bm3 bm3Var, am3 am3Var) {
        this.M = bm3Var;
        this.L = am3Var;
    }

    @Override
    public final int Q0() {
        am3 am3Var = this.L;
        if (am3Var.s == 0 && this.M.x3() && am3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(mj2 mj2Var, fg9 fg9Var) {
        boolean z = o21.a;
        try {
            super.a0(mj2Var, fg9Var);
        } catch (IndexOutOfBoundsException e) {
            mf4.g(e, true);
            bm.f3(new bk3(this.L, (byte) 0));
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
        am3 am3Var = this.L;
        if (am3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new fl(this, am3Var, (byte) 14));
            this.K.addListener(new ni2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(t63.f);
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
    public final int n0(int r23, defpackage.mj2 r24, defpackage.fg9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck3.n0(int, mj2, fg9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        if (this.M.x3() && i == 1) {
            super.u0(recyclerView, fg9Var, i);
            return;
        }
        ta6 ta6Var = new ta6(recyclerView.getContext(), 0);
        ta6Var.a = i;
        v0(ta6Var);
    }
}
