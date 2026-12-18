package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class cn3 extends ug6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final ap3 L;
    public final bp3 M;

    public cn3(bp3 bp3Var, ap3 ap3Var) {
        this.M = bp3Var;
        this.L = ap3Var;
    }

    @Override
    public final int Q0() {
        ap3 ap3Var = this.L;
        if (ap3Var.s == 0 && this.M.F3() && ap3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(bl2 bl2Var, zn9 zn9Var) {
        boolean z = g31.a;
        try {
            super.a0(bl2Var, zn9Var);
        } catch (IndexOutOfBoundsException e) {
            pj4.g(e, true);
            cm.f3(new bn3(this.L, (byte) 0));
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
        ap3 ap3Var = this.L;
        if (ap3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new gl(this, ap3Var, (byte) 14));
            this.K.addListener(new bk2(this, (byte) 10));
            this.K.setDuration(200L);
            this.K.setInterpolator(i83.f);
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
    public final int n0(int r23, defpackage.bl2 r24, defpackage.zn9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn3.n0(int, bl2, zn9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, zn9Var, i);
            return;
        }
        wg6 wg6Var = new wg6(recyclerView.getContext(), 0);
        wg6Var.a = i;
        v0(wg6Var);
    }
}
