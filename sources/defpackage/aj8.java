package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class aj8 extends bn9 {
    public final boolean j3;
    public final jj8 k3;

    public aj8(jj8 jj8Var, Context context, f6c f6cVar, int i) {
        super(context, f6cVar);
        this.k3 = jj8Var;
        this.j3 = i;
    }

    @Override
    public final Integer c1(int i) {
        jj8 jj8Var = this.k3;
        if ((i >= jj8Var.f0 && i < jj8Var.g0) || (i >= jj8Var.h0 && i < jj8Var.i0)) {
            return 0;
        }
        return super.c1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        jj8 jj8Var = this.k3;
        pj8 pj8Var = jj8Var.I;
        if (jj8Var.K && pj8Var != null && jj8Var.J != null) {
            int save = canvas.save();
            canvas.translate(pj8Var.getLeft() + jj8Var.J.getLeft(), jj8Var.J.getTop());
            pj8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        reb rebVar;
        super.onLayout(z, i, i2, i3, i4);
        jj8 jj8Var = this.k3;
        jj8Var.h();
        if (jj8Var.O != null) {
            if (jj8Var.N != null && jj8Var.b()) {
                jj8Var.N.q(false);
                return;
            }
            return;
        }
        qj8 qj8Var = jj8Var.t0;
        if (this.j3) {
            rebVar = qj8Var.c;
        } else {
            rebVar = qj8Var.b;
        }
        if (rebVar != null && jj8Var.b()) {
            rebVar.a();
        }
    }
}
