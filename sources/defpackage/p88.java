package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class p88 extends lc9 {
    public final boolean f3;
    public final z88 g3;

    public p88(z88 z88Var, Context context, rtb rtbVar, int i) {
        super(context, rtbVar);
        this.g3 = z88Var;
        this.f3 = i;
    }

    @Override
    public final Integer a1(int i) {
        z88 z88Var = this.g3;
        if ((i >= z88Var.c0 && i < z88Var.d0) || (i >= z88Var.e0 && i < z88Var.f0)) {
            return 0;
        }
        return super.a1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        z88 z88Var = this.g3;
        f98 f98Var = z88Var.F;
        if (z88Var.H && f98Var != null && z88Var.G != null) {
            int save = canvas.save();
            canvas.translate(f98Var.getLeft() + z88Var.G.getLeft(), z88Var.G.getTop());
            f98Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        s2b s2bVar;
        super.onLayout(z, i, i2, i3, i4);
        z88 z88Var = this.g3;
        z88Var.h();
        if (z88Var.L != null) {
            if (z88Var.K != null && z88Var.b()) {
                z88Var.K.o(false);
                return;
            }
            return;
        }
        g98 g98Var = z88Var.q0;
        if (this.f3) {
            s2bVar = g98Var.c;
        } else {
            s2bVar = g98Var.b;
        }
        if (s2bVar != null && z88Var.b()) {
            s2bVar.a();
        }
    }
}
