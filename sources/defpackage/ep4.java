package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
public final class ep4 extends View {
    public final byte a;
    public final ip4 b;

    public ep4(ip4 ip4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = ip4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        ip4 ip4Var = this.b;
        switch (b) {
            case 0:
                ip4Var.q.reset();
                ip4Var.b(canvas, true);
                return;
            default:
                Matrix matrix = ip4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + nm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                ip4Var.b(canvas, false);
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
