package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class ol4 extends View {
    public final byte a;
    public final sl4 b;

    public ol4(sl4 sl4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = sl4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        sl4 sl4Var = this.b;
        switch (b) {
            case 0:
                sl4Var.q.reset();
                sl4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = sl4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + hl.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                sl4Var.b(canvas, false);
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
