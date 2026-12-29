package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class fp4 extends View {
    public final byte a;
    public final jp4 b;

    public fp4(jp4 jp4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = jp4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        jp4 jp4Var = this.b;
        switch (b) {
            case 0:
                jp4Var.q.reset();
                jp4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = jp4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + nm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                jp4Var.b(canvas, false);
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
