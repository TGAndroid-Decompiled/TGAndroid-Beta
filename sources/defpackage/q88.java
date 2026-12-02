package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class q88 extends mc9 {
    public final boolean f3;
    public final a98 g3;

    public q88(a98 a98Var, Context context, stb stbVar, int i) {
        super(context, stbVar);
        this.g3 = a98Var;
        this.f3 = i;
    }

    @Override
    public final Integer a1(int i) {
        a98 a98Var = this.g3;
        if ((i >= a98Var.c0 && i < a98Var.d0) || (i >= a98Var.e0 && i < a98Var.f0)) {
            return 0;
        }
        return super.a1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        a98 a98Var = this.g3;
        g98 g98Var = a98Var.F;
        if (a98Var.H && g98Var != null && a98Var.G != null) {
            int save = canvas.save();
            canvas.translate(g98Var.getLeft() + a98Var.G.getLeft(), a98Var.G.getTop());
            g98Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        t2b t2bVar;
        super.onLayout(z, i, i2, i3, i4);
        a98 a98Var = this.g3;
        a98Var.h();
        if (a98Var.L != null) {
            if (a98Var.K != null && a98Var.b()) {
                a98Var.K.o(false);
                return;
            }
            return;
        }
        h98 h98Var = a98Var.q0;
        if (this.f3) {
            t2bVar = h98Var.c;
        } else {
            t2bVar = h98Var.b;
        }
        if (t2bVar != null && a98Var.b()) {
            t2bVar.a();
        }
    }
}
