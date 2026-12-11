package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
public final class ks7 extends dz8 implements rz5 {
    private final Path b;
    public final Matrix c;

    public ks7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override
    public final void d(pz5 pz5Var) {
        if (getAlpha() > 0.0f && (getBackground() instanceof rm0)) {
            float scaleX = getScaleX();
            float scaleY = getScaleY();
            Matrix matrix = this.c;
            matrix.setScale(scaleX, scaleY);
            ((rm0) getBackground()).m().transform(matrix, this.b);
            pz5Var.a(this.b);
        }
    }
}
