package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class jl4 extends View {
    public final byte a;
    public final nl4 b;

    public jl4(nl4 nl4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = nl4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        nl4 nl4Var = this.b;
        switch (b) {
            case 0:
                nl4Var.q.reset();
                nl4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = nl4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + gl.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                nl4Var.b(canvas, false);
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
