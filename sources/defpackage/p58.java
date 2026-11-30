package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class p58 extends l99 {
    public final boolean f3;
    public final z58 g3;

    public p58(z58 z58Var, Context context, kqb kqbVar, int i) {
        super(context, kqbVar);
        this.g3 = z58Var;
        this.f3 = i;
    }

    @Override
    public final Integer Z0(int i) {
        z58 z58Var = this.g3;
        if ((i >= z58Var.c0 && i < z58Var.d0) || (i >= z58Var.e0 && i < z58Var.f0)) {
            return 0;
        }
        return super.Z0(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        z58 z58Var = this.g3;
        f68 f68Var = z58Var.F;
        if (z58Var.H && f68Var != null && z58Var.G != null) {
            int save = canvas.save();
            canvas.translate(f68Var.getLeft() + z58Var.G.getLeft(), z58Var.G.getTop());
            f68Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        nza nzaVar;
        super.onLayout(z, i, i2, i3, i4);
        z58 z58Var = this.g3;
        z58Var.h();
        if (z58Var.L != null) {
            if (z58Var.K != null && z58Var.b()) {
                z58Var.K.o(false);
                return;
            }
            return;
        }
        g68 g68Var = z58Var.q0;
        if (this.f3) {
            nzaVar = g68Var.c;
        } else {
            nzaVar = g68Var.b;
        }
        if (nzaVar != null && z58Var.b()) {
            nzaVar.a();
        }
    }
}
