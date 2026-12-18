package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
public final class nz7 extends d79 implements v56 {
    private final Path b;
    public final Matrix c;

    public nz7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override
    public final void d(t56 t56Var) {
        if (getAlpha() > 0.0f && (getBackground() instanceof hn0)) {
            float scaleX = getScaleX();
            float scaleY = getScaleY();
            Matrix matrix = this.c;
            matrix.setScale(scaleX, scaleY);
            ((hn0) getBackground()).m().transform(matrix, this.b);
            t56Var.a(this.b);
        }
    }
}
