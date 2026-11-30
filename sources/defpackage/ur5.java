package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import org.telegram.ui.Components.r;
public final class ur5 extends TextureView {
    public final byte a;
    public final Object b;

    public ur5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        sr9 sr9Var;
        switch (this.a) {
            case 0:
                r rVar = (r) this.b;
                if (!rVar.K0 && (sr9Var = rVar.S) != null && sr9Var.a == 3) {
                    rVar.K0 = true;
                    try {
                        rVar.I0 = SystemClock.elapsedRealtimeNanos();
                        rVar.B();
                    } finally {
                        rVar.K0 = false;
                    }
                }
                super.invalidate();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                View.MeasureSpec.getSize(i);
                super.onMeasure(i, i2);
                return;
            case 2:
                yra yraVar = (yra) this.b;
                setMeasuredDimension(yraVar.g, yraVar.h);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setTransform(Matrix matrix) {
        switch (this.a) {
            case 1:
                super.setTransform(matrix);
                og4 og4Var = ((ab8) this.b).m0;
                if (og4Var != null) {
                    int width = getWidth();
                    int height = getHeight();
                    yl0 yl0Var = og4Var.J;
                    if (yl0Var != null) {
                        Matrix matrix2 = yl0Var.v;
                        matrix.invert(matrix2);
                        float f = width;
                        float f2 = height;
                        matrix2.preScale(f, f2);
                        matrix2.postScale(1.0f / f, 1.0f / f2);
                        yl0Var.c(matrix2);
                        og4Var.b(false, false, false);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.setTransform(matrix);
                return;
        }
    }
}
