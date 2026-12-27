package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import org.telegram.ui.Components.s;
public final class g36 extends TextureView {
    public final byte a;
    public final Object b;

    public g36(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        x6a x6aVar;
        switch (this.a) {
            case 0:
                s sVar = (s) this.b;
                ble bleVar = sVar.T;
                if (bleVar.u) {
                    bleVar.invalidateSelf();
                }
                sVar.V();
                sVar.D(false);
                if (!sVar.M0 && (x6aVar = sVar.a0) != null && x6aVar.a == 3) {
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
                q8b q8bVar = (q8b) this.b;
                setMeasuredDimension(q8bVar.g, q8bVar.h);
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
                do4 do4Var = ((sp8) this.b).p0;
                if (do4Var != null) {
                    int width = getWidth();
                    int height = getHeight();
                    uo0 uo0Var = do4Var.M;
                    if (uo0Var != null) {
                        Matrix matrix2 = uo0Var.v;
                        matrix.invert(matrix2);
                        float f = width;
                        float f2 = height;
                        matrix2.preScale(f, f2);
                        matrix2.postScale(1.0f / f, 1.0f / f2);
                        uo0Var.c(matrix2);
                        do4Var.b(false, false, false);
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
