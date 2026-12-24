package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ho3 extends di6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final fq3 L;
    public final gq3 M;

    public ho3(gq3 gq3Var, fq3 fq3Var) {
        this.M = gq3Var;
        this.L = fq3Var;
    }

    @Override
    public final int Q0() {
        fq3 fq3Var = this.L;
        if (fq3Var.s == 0 && this.M.F3() && fq3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(em2 em2Var, sp9 sp9Var) {
        boolean z = g41.a;
        try {
            super.a0(em2Var, sp9Var);
        } catch (IndexOutOfBoundsException e) {
            tk4.g(e, true);
            cn.g3(new go3(this.L, (byte) 0));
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
        fq3 fq3Var = this.L;
        if (fq3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new gm(this, fq3Var, (byte) 14));
            this.K.addListener(new zi2(this, (byte) 12));
            this.K.setDuration(200L);
            this.K.setInterpolator(m93.f);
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
    public final int n0(int r23, defpackage.em2 r24, defpackage.sp9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho3.n0(int, em2, sp9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, sp9Var, i);
            return;
        }
        fi6 fi6Var = new fi6(recyclerView.getContext(), 0);
        fi6Var.a = i;
        v0(fi6Var);
    }
}
