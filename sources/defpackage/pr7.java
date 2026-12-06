package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
public final class pr7 extends gy8 implements py5 {
    private final Path b;
    public final Matrix c;

    public pr7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override
    public final void f(ny5 ny5Var) {
        if (getAlpha() > 0.0f && (getBackground() instanceof lm0)) {
            float scaleX = getScaleX();
            float scaleY = getScaleY();
            Matrix matrix = this.c;
            matrix.setScale(scaleX, scaleY);
            ((lm0) getBackground()).m().transform(matrix, this.b);
            ny5Var.a(this.b);
        }
    }
}
