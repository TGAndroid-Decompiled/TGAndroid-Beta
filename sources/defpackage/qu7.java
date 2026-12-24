package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
public final class qu7 extends y19 implements d16 {
    private final Path b;
    public final Matrix c;

    public qu7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override
    public final void d(b16 b16Var) {
        if (getAlpha() > 0.0f && (getBackground() instanceof qm0)) {
            float scaleX = getScaleX();
            float scaleY = getScaleY();
            Matrix matrix = this.c;
            matrix.setScale(scaleX, scaleY);
            ((qm0) getBackground()).m().transform(matrix, this.b);
            b16Var.a(this.b);
        }
    }
}
