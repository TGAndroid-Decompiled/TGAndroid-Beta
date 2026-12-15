package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class dc8 extends ag9 {
    public final boolean g3;
    public final nc8 h3;

    public dc8(nc8 nc8Var, Context context, rxb rxbVar, int i) {
        super(context, rxbVar);
        this.h3 = nc8Var;
        this.g3 = i;
    }

    @Override
    public final Integer c1(int i) {
        nc8 nc8Var = this.h3;
        if ((i >= nc8Var.c0 && i < nc8Var.d0) || (i >= nc8Var.e0 && i < nc8Var.f0)) {
            return 0;
        }
        return super.c1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        nc8 nc8Var = this.h3;
        tc8 tc8Var = nc8Var.F;
        if (nc8Var.H && tc8Var != null && nc8Var.G != null) {
            int save = canvas.save();
            canvas.translate(tc8Var.getLeft() + nc8Var.G.getLeft(), nc8Var.G.getTop());
            tc8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        r6b r6bVar;
        super.onLayout(z, i, i2, i3, i4);
        nc8 nc8Var = this.h3;
        nc8Var.h();
        if (nc8Var.L != null) {
            if (nc8Var.K != null && nc8Var.b()) {
                nc8Var.K.q(false);
                return;
            }
            return;
        }
        uc8 uc8Var = nc8Var.q0;
        if (this.g3) {
            r6bVar = uc8Var.c;
        } else {
            r6bVar = uc8Var.b;
        }
        if (r6bVar != null && nc8Var.b()) {
            r6bVar.a();
        }
    }
}
