package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class ht4 extends View {
    public final byte a;
    public final lt4 b;

    public ht4(lt4 lt4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = lt4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        lt4 lt4Var = this.b;
        switch (b) {
            case 0:
                lt4Var.q.reset();
                lt4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = lt4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + cn.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                lt4Var.b(canvas, false);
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
