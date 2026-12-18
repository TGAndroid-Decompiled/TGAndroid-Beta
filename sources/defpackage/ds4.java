package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class ds4 extends View {
    public final byte a;
    public final hs4 b;

    public ds4(hs4 hs4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = hs4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        hs4 hs4Var = this.b;
        switch (b) {
            case 0:
                hs4Var.q.reset();
                hs4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = hs4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + cm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                hs4Var.b(canvas, false);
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
