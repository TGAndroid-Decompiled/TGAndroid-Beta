package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class hc8 extends eg9 {
    public final boolean g3;
    public final rc8 h3;

    public hc8(rc8 rc8Var, Context context, ayb aybVar, int i) {
        super(context, aybVar);
        this.h3 = rc8Var;
        this.g3 = i;
    }

    @Override
    public final Integer c1(int i) {
        rc8 rc8Var = this.h3;
        if ((i >= rc8Var.c0 && i < rc8Var.d0) || (i >= rc8Var.e0 && i < rc8Var.f0)) {
            return 0;
        }
        return super.c1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        rc8 rc8Var = this.h3;
        xc8 xc8Var = rc8Var.F;
        if (rc8Var.H && xc8Var != null && rc8Var.G != null) {
            int save = canvas.save();
            canvas.translate(xc8Var.getLeft() + rc8Var.G.getLeft(), rc8Var.G.getTop());
            xc8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        v6b v6bVar;
        super.onLayout(z, i, i2, i3, i4);
        rc8 rc8Var = this.h3;
        rc8Var.h();
        if (rc8Var.L != null) {
            if (rc8Var.K != null && rc8Var.b()) {
                rc8Var.K.q(false);
                return;
            }
            return;
        }
        yc8 yc8Var = rc8Var.q0;
        if (this.g3) {
            v6bVar = yc8Var.c;
        } else {
            v6bVar = yc8Var.b;
        }
        if (v6bVar != null && rc8Var.b()) {
            v6bVar.a();
        }
    }
}
