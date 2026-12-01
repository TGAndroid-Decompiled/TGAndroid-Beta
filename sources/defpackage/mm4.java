package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class mm4 extends View {
    public final byte a;
    public final qm4 b;

    public mm4(qm4 qm4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = qm4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        qm4 qm4Var = this.b;
        switch (b) {
            case 0:
                qm4Var.q.reset();
                qm4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = qm4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + gl.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                qm4Var.b(canvas, false);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                this.b.g();
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }
}
