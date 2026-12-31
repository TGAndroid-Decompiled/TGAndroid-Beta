package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class tm4 extends View {
    public final byte a;
    public final xm4 b;

    public tm4(xm4 xm4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = xm4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        xm4 xm4Var = this.b;
        switch (b) {
            case 0:
                xm4Var.q.reset();
                xm4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = xm4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + pm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                xm4Var.b(canvas, false);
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
