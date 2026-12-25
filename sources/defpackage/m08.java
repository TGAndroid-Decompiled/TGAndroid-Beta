package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
public final class m08 extends s79 implements a76 {
    private final Path b;
    public final Matrix c;

    public m08(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override
    public final void e(y66 y66Var) {
        if (getAlpha() > 0.0f && (getBackground() instanceof ho0)) {
            float scaleX = getScaleX();
            float scaleY = getScaleY();
            Matrix matrix = this.c;
            matrix.setScale(scaleX, scaleY);
            ((ho0) getBackground()).m().transform(matrix, this.b);
            y66Var.a(this.b);
        }
    }
}
