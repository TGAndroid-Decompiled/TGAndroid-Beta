package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import org.telegram.ui.Components.s;
public final class l36 extends TextureView {
    public final byte a;
    public final Object b;

    public l36(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        e6a e6aVar;
        switch (this.a) {
            case 0:
                s sVar = (s) this.b;
                k0d k0dVar = sVar.T;
                if (k0dVar.u) {
                    k0dVar.invalidateSelf();
                }
                sVar.V();
                sVar.D(false);
                if (!sVar.M0 && (e6aVar = sVar.a0) != null && e6aVar.a == 3) {
                    sVar.M0 = true;
                    try {
                        sVar.K0 = SystemClock.elapsedRealtimeNanos();
                        sVar.d0();
                    } finally {
                        sVar.M0 = false;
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
                y7b y7bVar = (y7b) this.b;
                setMeasuredDimension(y7bVar.g, y7bVar.h);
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
                io4 io4Var = ((xo8) this.b).p0;
                if (io4Var != null) {
                    int width = getWidth();
                    int height = getHeight();
                    xo0 xo0Var = io4Var.M;
                    if (xo0Var != null) {
                        Matrix matrix2 = xo0Var.v;
                        matrix.invert(matrix2);
                        float f = width;
                        float f2 = height;
                        matrix2.preScale(f, f2);
                        matrix2.postScale(1.0f / f, 1.0f / f2);
                        xo0Var.c(matrix2);
                        io4Var.b(false, false, false);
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
