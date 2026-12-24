package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class jo4 extends View {
    public final byte a;
    public final no4 b;

    public jo4(no4 no4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = no4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        no4 no4Var = this.b;
        switch (b) {
            case 0:
                no4Var.q.reset();
                no4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = no4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + bm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                no4Var.b(canvas, false);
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
