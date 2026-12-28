package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
public final class qt7 extends am8 implements d16 {
    private final Path b;
    public final Matrix c;

    public qt7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override
    public final void e(b16 b16Var) {
        if (getAlpha() > 0.0f && (getBackground() instanceof in0)) {
            float scaleX = getScaleX();
            float scaleY = getScaleY();
            Matrix matrix = this.c;
            matrix.setScale(scaleX, scaleY);
            ((in0) getBackground()).m().transform(matrix, this.b);
            b16Var.a(this.b);
        }
    }
}
