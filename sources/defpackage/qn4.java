package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class qn4 extends View {
    public final byte a;
    public final un4 b;

    public qn4(un4 un4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = un4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        un4 un4Var = this.b;
        switch (b) {
            case 0:
                un4Var.q.reset();
                un4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = un4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + ul.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                un4Var.b(canvas, false);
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
