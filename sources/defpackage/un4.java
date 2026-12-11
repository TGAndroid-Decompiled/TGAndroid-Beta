package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class un4 extends View {
    public final byte a;
    public final yn4 b;

    public un4(yn4 yn4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = yn4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        yn4 yn4Var = this.b;
        switch (b) {
            case 0:
                yn4Var.q.reset();
                yn4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = yn4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + am.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                yn4Var.b(canvas, false);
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
