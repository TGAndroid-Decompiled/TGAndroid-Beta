package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
public final class a18 extends p89 implements d76 {
    private final Path b;
    public final Matrix c;

    public a18(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override
    public final void e(b76 b76Var) {
        if (getAlpha() > 0.0f && (getBackground() instanceof io0)) {
            float scaleX = getScaleX();
            float scaleY = getScaleY();
            Matrix matrix = this.c;
            matrix.setScale(scaleX, scaleY);
            ((io0) getBackground()).m().transform(matrix, this.b);
            b76Var.a(this.b);
        }
    }
}
