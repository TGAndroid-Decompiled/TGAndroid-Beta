package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class gc8 extends dg9 {
    public final boolean g3;
    public final qc8 h3;

    public gc8(qc8 qc8Var, Context context, yxb yxbVar, int i) {
        super(context, yxbVar);
        this.h3 = qc8Var;
        this.g3 = i;
    }

    @Override
    public final Integer c1(int i) {
        qc8 qc8Var = this.h3;
        if ((i >= qc8Var.c0 && i < qc8Var.d0) || (i >= qc8Var.e0 && i < qc8Var.f0)) {
            return 0;
        }
        return super.c1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        qc8 qc8Var = this.h3;
        wc8 wc8Var = qc8Var.F;
        if (qc8Var.H && wc8Var != null && qc8Var.G != null) {
            int save = canvas.save();
            canvas.translate(wc8Var.getLeft() + qc8Var.G.getLeft(), qc8Var.G.getTop());
            wc8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        u6b u6bVar;
        super.onLayout(z, i, i2, i3, i4);
        qc8 qc8Var = this.h3;
        qc8Var.h();
        if (qc8Var.L != null) {
            if (qc8Var.K != null && qc8Var.b()) {
                qc8Var.K.q(false);
                return;
            }
            return;
        }
        xc8 xc8Var = qc8Var.q0;
        if (this.g3) {
            u6bVar = xc8Var.c;
        } else {
            u6bVar = xc8Var.b;
        }
        if (u6bVar != null && qc8Var.b()) {
            u6bVar.a();
        }
    }
}
