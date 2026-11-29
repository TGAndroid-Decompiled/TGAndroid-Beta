package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class rl4 extends View {
    public final byte a;
    public final vl4 b;

    public rl4(vl4 vl4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = vl4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        vl4 vl4Var = this.b;
        switch (b) {
            case 0:
                vl4Var.q.reset();
                vl4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = vl4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + hm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                vl4Var.b(canvas, false);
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
