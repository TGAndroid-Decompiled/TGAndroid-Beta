package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class dl3 extends xb6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final zm3 L;
    public final an3 M;

    public dl3(an3 an3Var, zm3 zm3Var) {
        this.M = an3Var;
        this.L = zm3Var;
    }

    @Override
    public final int Q0() {
        zm3 zm3Var = this.L;
        if (zm3Var.s == 0 && this.M.F3() && zm3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(jj2 jj2Var, zh9 zh9Var) {
        boolean z = z21.a;
        try {
            super.a0(jj2Var, zh9Var);
        } catch (IndexOutOfBoundsException e) {
            ug4.g(e, true);
            nm.h3(new cl3(this.L, (byte) 0));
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
        zm3 zm3Var = this.L;
        if (zm3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new rl(this, zm3Var, (byte) 14));
            this.K.addListener(new dh2(this, (byte) 11));
            this.K.setDuration(200L);
            this.K.setInterpolator(i63.f);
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
    public final int n0(int r23, defpackage.jj2 r24, defpackage.zh9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl3.n0(int, jj2, zh9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, zh9 zh9Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, zh9Var, i);
            return;
        }
        zb6 zb6Var = new zb6(recyclerView.getContext(), 0);
        zb6Var.a = i;
        v0(zb6Var);
    }
}
