package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class jc8 extends gg9 {
    public final boolean g3;
    public final tc8 h3;

    public jc8(tc8 tc8Var, Context context, cyb cybVar, int i) {
        super(context, cybVar);
        this.h3 = tc8Var;
        this.g3 = i;
    }

    @Override
    public final Integer c1(int i) {
        tc8 tc8Var = this.h3;
        if ((i >= tc8Var.c0 && i < tc8Var.d0) || (i >= tc8Var.e0 && i < tc8Var.f0)) {
            return 0;
        }
        return super.c1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        tc8 tc8Var = this.h3;
        zc8 zc8Var = tc8Var.F;
        if (tc8Var.H && zc8Var != null && tc8Var.G != null) {
            int save = canvas.save();
            canvas.translate(zc8Var.getLeft() + tc8Var.G.getLeft(), tc8Var.G.getTop());
            zc8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x6b x6bVar;
        super.onLayout(z, i, i2, i3, i4);
        tc8 tc8Var = this.h3;
        tc8Var.h();
        if (tc8Var.L != null) {
            if (tc8Var.K != null && tc8Var.b()) {
                tc8Var.K.q(false);
                return;
            }
            return;
        }
        ad8 ad8Var = tc8Var.q0;
        if (this.g3) {
            x6bVar = ad8Var.c;
        } else {
            x6bVar = ad8Var.b;
        }
        if (x6bVar != null && tc8Var.b()) {
            x6bVar.a();
        }
    }
}
