package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
public final class pq7 extends yi8 implements tx5 {
    private final Path b;
    public final Matrix c;

    public pq7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override
    public final void e(rx5 rx5Var) {
        if (getAlpha() > 0.0f && (getBackground() instanceof cn0)) {
            float scaleX = getScaleX();
            float scaleY = getScaleY();
            Matrix matrix = this.c;
            matrix.setScale(scaleX, scaleY);
            ((cn0) getBackground()).m().transform(matrix, this.b);
            rx5Var.a(this.b);
        }
    }
}
