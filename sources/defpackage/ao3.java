package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ao3 extends xh6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final yp3 L;
    public final zp3 M;

    public ao3(zp3 zp3Var, yp3 yp3Var) {
        this.M = zp3Var;
        this.L = yp3Var;
    }

    @Override
    public final int Q0() {
        yp3 yp3Var = this.L;
        if (yp3Var.s == 0 && this.M.F3() && yp3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(vl2 vl2Var, mp9 mp9Var) {
        boolean z = a41.a;
        try {
            super.a0(vl2Var, mp9Var);
        } catch (IndexOutOfBoundsException e) {
            mk4.g(e, true);
            an.h3(new zn3(this.L, (byte) 0));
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
        yp3 yp3Var = this.L;
        if (yp3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new em(this, yp3Var, (byte) 14));
            this.K.addListener(new qi2(this, (byte) 12));
            this.K.setDuration(200L);
            this.K.setInterpolator(d93.f);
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
    public final int n0(int r23, defpackage.vl2 r24, defpackage.mp9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao3.n0(int, vl2, mp9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, mp9Var, i);
            return;
        }
        zh6 zh6Var = new zh6(recyclerView.getContext(), 0);
        zh6Var.a = i;
        v0(zh6Var);
    }
}
