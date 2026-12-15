package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
public final class nt7 extends m09 implements s06 {
    private final Path b;
    public final Matrix c;

    public nt7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override
    public final void d(q06 q06Var) {
        if (getAlpha() > 0.0f && (getBackground() instanceof rm0)) {
            float scaleX = getScaleX();
            float scaleY = getScaleY();
            Matrix matrix = this.c;
            matrix.setScale(scaleX, scaleY);
            ((rm0) getBackground()).m().transform(matrix, this.b);
            q06Var.a(this.b);
        }
    }
}
