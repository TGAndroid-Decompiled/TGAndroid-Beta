package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import org.telegram.ui.Components.s;
public final class rx5 extends TextureView {
    public final byte a;
    public final Object b;

    public rx5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        nx9 nx9Var;
        switch (this.a) {
            case 0:
                s sVar = (s) this.b;
                mbf mbfVar = sVar.T;
                if (mbfVar.u) {
                    mbfVar.invalidateSelf();
                }
                sVar.V();
                sVar.D(false);
                if (!sVar.M0 && (nx9Var = sVar.a0) != null && nx9Var.a == 3) {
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
                oxa oxaVar = (oxa) this.b;
                setMeasuredDimension(oxaVar.g, oxaVar.h);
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
                lk4 lk4Var = ((kh8) this.b).p0;
                if (lk4Var != null) {
                    int width = getWidth();
                    int height = getHeight();
                    yn0 yn0Var = lk4Var.M;
                    if (yn0Var != null) {
                        Matrix matrix2 = yn0Var.v;
                        matrix.invert(matrix2);
                        float f = width;
                        float f2 = height;
                        matrix2.preScale(f, f2);
                        matrix2.postScale(1.0f / f, 1.0f / f2);
                        yn0Var.c(matrix2);
                        lk4Var.b(false, false, false);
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
