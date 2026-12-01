package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class a88 extends ub9 {
    public final boolean f3;
    public final k88 g3;

    public a88(k88 k88Var, Context context, atb atbVar, int i) {
        super(context, atbVar);
        this.g3 = k88Var;
        this.f3 = i;
    }

    @Override
    public final Integer a1(int i) {
        k88 k88Var = this.g3;
        if ((i >= k88Var.c0 && i < k88Var.d0) || (i >= k88Var.e0 && i < k88Var.f0)) {
            return 0;
        }
        return super.a1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        k88 k88Var = this.g3;
        q88 q88Var = k88Var.F;
        if (k88Var.H && q88Var != null && k88Var.G != null) {
            int save = canvas.save();
            canvas.translate(q88Var.getLeft() + k88Var.G.getLeft(), k88Var.G.getTop());
            q88Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a2b a2bVar;
        super.onLayout(z, i, i2, i3, i4);
        k88 k88Var = this.g3;
        k88Var.h();
        if (k88Var.L != null) {
            if (k88Var.K != null && k88Var.b()) {
                k88Var.K.o(false);
                return;
            }
            return;
        }
        r88 r88Var = k88Var.q0;
        if (this.f3) {
            a2bVar = r88Var.c;
        } else {
            a2bVar = r88Var.b;
        }
        if (a2bVar != null && k88Var.b()) {
            a2bVar.a();
        }
    }
}
