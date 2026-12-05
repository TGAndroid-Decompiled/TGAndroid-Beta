package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class pn4 extends View {
    public final byte a;
    public final tn4 b;

    public pn4(tn4 tn4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = tn4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        tn4 tn4Var = this.b;
        switch (b) {
            case 0:
                tn4Var.q.reset();
                tn4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = tn4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + pl.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                tn4Var.b(canvas, false);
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
