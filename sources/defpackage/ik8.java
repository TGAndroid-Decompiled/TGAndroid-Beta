package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ik8 extends oo9 {
    public final boolean i3;
    public final rk8 j3;

    public ik8(rk8 rk8Var, Context context, krd krdVar, int i) {
        super(context, krdVar);
        this.j3 = rk8Var;
        this.i3 = i;
    }

    @Override
    public final Integer d1(int i) {
        rk8 rk8Var = this.j3;
        if ((i >= rk8Var.f0 && i < rk8Var.g0) || (i >= rk8Var.h0 && i < rk8Var.i0)) {
            return 0;
        }
        return super.d1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        rk8 rk8Var = this.j3;
        xk8 xk8Var = rk8Var.I;
        if (rk8Var.K && xk8Var != null && rk8Var.J != null) {
            int save = canvas.save();
            canvas.translate(xk8Var.getLeft() + rk8Var.J.getLeft(), rk8Var.J.getTop());
            xk8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        jgb jgbVar;
        super.onLayout(z, i, i2, i3, i4);
        rk8 rk8Var = this.j3;
        rk8Var.h();
        if (rk8Var.O != null) {
            if (rk8Var.N != null && rk8Var.b()) {
                rk8Var.N.q(false);
                return;
            }
            return;
        }
        yk8 yk8Var = rk8Var.t0;
        if (this.i3) {
            jgbVar = yk8Var.c;
        } else {
            jgbVar = yk8Var.b;
        }
        if (jgbVar != null && rk8Var.b()) {
            jgbVar.a();
        }
    }
}
