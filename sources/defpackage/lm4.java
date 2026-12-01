package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class lm4 extends View {
    public final byte a;
    public final pm4 b;

    public lm4(pm4 pm4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pm4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        pm4 pm4Var = this.b;
        switch (b) {
            case 0:
                pm4Var.q.reset();
                pm4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = pm4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + gl.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                pm4Var.b(canvas, false);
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
