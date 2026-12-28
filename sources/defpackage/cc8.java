package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class cc8 extends kf9 {
    public final boolean i3;
    public final mc8 j3;

    public cc8(mc8 mc8Var, Context context, wie wieVar, int i) {
        super(context, wieVar);
        this.j3 = mc8Var;
        this.i3 = i;
    }

    @Override
    public final Integer d1(int i) {
        mc8 mc8Var = this.j3;
        if ((i >= mc8Var.f0 && i < mc8Var.g0) || (i >= mc8Var.h0 && i < mc8Var.i0)) {
            return 0;
        }
        return super.d1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        mc8 mc8Var = this.j3;
        tc8 tc8Var = mc8Var.I;
        if (mc8Var.K && tc8Var != null && mc8Var.J != null) {
            int save = canvas.save();
            canvas.translate(tc8Var.getLeft() + mc8Var.J.getLeft(), mc8Var.J.getTop());
            tc8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        f5b f5bVar;
        super.onLayout(z, i, i2, i3, i4);
        mc8 mc8Var = this.j3;
        mc8Var.h();
        if (mc8Var.O != null) {
            if (mc8Var.N != null && mc8Var.b()) {
                mc8Var.N.q(false);
                return;
            }
            return;
        }
        uc8 uc8Var = mc8Var.t0;
        if (this.i3) {
            f5bVar = uc8Var.c;
        } else {
            f5bVar = uc8Var.b;
        }
        if (f5bVar != null && mc8Var.b()) {
            f5bVar.a();
        }
    }
}
