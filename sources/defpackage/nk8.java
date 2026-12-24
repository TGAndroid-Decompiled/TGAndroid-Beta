package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class nk8 extends uo9 {
    public final boolean i3;
    public final wk8 j3;

    public nk8(wk8 wk8Var, Context context, h8c h8cVar, int i) {
        super(context, h8cVar);
        this.j3 = wk8Var;
        this.i3 = i;
    }

    @Override
    public final Integer d1(int i) {
        wk8 wk8Var = this.j3;
        if ((i >= wk8Var.f0 && i < wk8Var.g0) || (i >= wk8Var.h0 && i < wk8Var.i0)) {
            return 0;
        }
        return super.d1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        wk8 wk8Var = this.j3;
        cl8 cl8Var = wk8Var.I;
        if (wk8Var.K && cl8Var != null && wk8Var.J != null) {
            int save = canvas.save();
            canvas.translate(cl8Var.getLeft() + wk8Var.J.getLeft(), wk8Var.J.getTop());
            cl8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        pgb pgbVar;
        super.onLayout(z, i, i2, i3, i4);
        wk8 wk8Var = this.j3;
        wk8Var.h();
        if (wk8Var.O != null) {
            if (wk8Var.N != null && wk8Var.b()) {
                wk8Var.N.q(false);
                return;
            }
            return;
        }
        dl8 dl8Var = wk8Var.t0;
        if (this.i3) {
            pgbVar = dl8Var.c;
        } else {
            pgbVar = dl8Var.b;
        }
        if (pgbVar != null && wk8Var.b()) {
            pgbVar.a();
        }
    }
}
