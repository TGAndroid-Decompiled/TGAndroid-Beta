package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
public final class lt7 extends k09 implements q06 {
    private final Path b;
    public final Matrix c;

    public lt7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override
    public final void d(o06 o06Var) {
        if (getAlpha() > 0.0f && (getBackground() instanceof rm0)) {
            float scaleX = getScaleX();
            float scaleY = getScaleY();
            Matrix matrix = this.c;
            matrix.setScale(scaleX, scaleY);
            ((rm0) getBackground()).m().transform(matrix, this.b);
            o06Var.a(this.b);
        }
    }
}
