package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
public final class jr7 extends yx8 implements ky5 {
    private final Path b;
    public final Matrix c;

    public jr7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override
    public final void f(iy5 iy5Var) {
        if (getAlpha() > 0.0f && (getBackground() instanceof hm0)) {
            float scaleX = getScaleX();
            float scaleY = getScaleY();
            Matrix matrix = this.c;
            matrix.setScale(scaleX, scaleY);
            ((hm0) getBackground()).m().transform(matrix, this.b);
            iy5Var.a(this.b);
        }
    }
}
