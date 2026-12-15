package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class io4 extends View {
    public final byte a;
    public final mo4 b;

    public io4(mo4 mo4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = mo4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        mo4 mo4Var = this.b;
        switch (b) {
            case 0:
                mo4Var.q.reset();
                mo4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = mo4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + bm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                mo4Var.b(canvas, false);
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
