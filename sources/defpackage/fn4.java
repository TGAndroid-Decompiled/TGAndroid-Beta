package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class fn4 extends View {
    public final byte a;
    public final jn4 b;

    public fn4(jn4 jn4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = jn4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        jn4 jn4Var = this.b;
        switch (b) {
            case 0:
                jn4Var.q.reset();
                jn4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = jn4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + ol.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                jn4Var.b(canvas, false);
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
