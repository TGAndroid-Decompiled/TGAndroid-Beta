package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class bb8 extends ye9 {
    public final boolean g3;
    public final lb8 h3;

    public bb8(lb8 lb8Var, Context context, ewb ewbVar, int i) {
        super(context, ewbVar);
        this.h3 = lb8Var;
        this.g3 = i;
    }

    @Override
    public final Integer b1(int i) {
        lb8 lb8Var = this.h3;
        if ((i >= lb8Var.c0 && i < lb8Var.d0) || (i >= lb8Var.e0 && i < lb8Var.f0)) {
            return 0;
        }
        return super.b1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        lb8 lb8Var = this.h3;
        rb8 rb8Var = lb8Var.F;
        if (lb8Var.H && rb8Var != null && lb8Var.G != null) {
            int save = canvas.save();
            canvas.translate(rb8Var.getLeft() + lb8Var.G.getLeft(), lb8Var.G.getTop());
            rb8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        f5b f5bVar;
        super.onLayout(z, i, i2, i3, i4);
        lb8 lb8Var = this.h3;
        lb8Var.h();
        if (lb8Var.L != null) {
            if (lb8Var.K != null && lb8Var.b()) {
                lb8Var.K.p(false);
                return;
            }
            return;
        }
        sb8 sb8Var = lb8Var.q0;
        if (this.g3) {
            f5bVar = sb8Var.c;
        } else {
            f5bVar = sb8Var.b;
        }
        if (f5bVar != null && lb8Var.b()) {
            f5bVar.a();
        }
    }
}
