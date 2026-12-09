package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class kb8 extends hf9 {
    public final boolean g3;
    public final ub8 h3;

    public kb8(ub8 ub8Var, Context context, iwb iwbVar, int i) {
        super(context, iwbVar);
        this.h3 = ub8Var;
        this.g3 = i;
    }

    @Override
    public final Integer b1(int i) {
        ub8 ub8Var = this.h3;
        if ((i >= ub8Var.c0 && i < ub8Var.d0) || (i >= ub8Var.e0 && i < ub8Var.f0)) {
            return 0;
        }
        return super.b1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ub8 ub8Var = this.h3;
        ac8 ac8Var = ub8Var.F;
        if (ub8Var.H && ac8Var != null && ub8Var.G != null) {
            int save = canvas.save();
            canvas.translate(ac8Var.getLeft() + ub8Var.G.getLeft(), ub8Var.G.getTop());
            ac8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        j5b j5bVar;
        super.onLayout(z, i, i2, i3, i4);
        ub8 ub8Var = this.h3;
        ub8Var.h();
        if (ub8Var.L != null) {
            if (ub8Var.K != null && ub8Var.b()) {
                ub8Var.K.r(false);
                return;
            }
            return;
        }
        bc8 bc8Var = ub8Var.q0;
        if (this.g3) {
            j5bVar = bc8Var.c;
        } else {
            j5bVar = bc8Var.b;
        }
        if (j5bVar != null && ub8Var.b()) {
            j5bVar.a();
        }
    }
}
