package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class lj8 extends un9 {
    public final boolean i3;
    public final vj8 j3;

    public lj8(vj8 vj8Var, Context context, z6c z6cVar, int i) {
        super(context, z6cVar);
        this.j3 = vj8Var;
        this.i3 = i;
    }

    @Override
    public final Integer d1(int i) {
        vj8 vj8Var = this.j3;
        if ((i >= vj8Var.f0 && i < vj8Var.g0) || (i >= vj8Var.h0 && i < vj8Var.i0)) {
            return 0;
        }
        return super.d1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        vj8 vj8Var = this.j3;
        bk8 bk8Var = vj8Var.I;
        if (vj8Var.K && bk8Var != null && vj8Var.J != null) {
            int save = canvas.save();
            canvas.translate(bk8Var.getLeft() + vj8Var.J.getLeft(), vj8Var.J.getTop());
            bk8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        qfb qfbVar;
        super.onLayout(z, i, i2, i3, i4);
        vj8 vj8Var = this.j3;
        vj8Var.h();
        if (vj8Var.O != null) {
            if (vj8Var.N != null && vj8Var.b()) {
                vj8Var.N.q(false);
                return;
            }
            return;
        }
        ck8 ck8Var = vj8Var.t0;
        if (this.i3) {
            qfbVar = ck8Var.c;
        } else {
            qfbVar = ck8Var.b;
        }
        if (qfbVar != null && vj8Var.b()) {
            qfbVar.a();
        }
    }
}
