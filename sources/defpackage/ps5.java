package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import org.telegram.ui.Components.r;
public final class ps5 extends TextureView {
    public final byte a;
    public final Object b;

    public ps5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        as9 as9Var;
        switch (this.a) {
            case 0:
                r rVar = (r) this.b;
                if (!rVar.K0 && (as9Var = rVar.S) != null && as9Var.a == 3) {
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
                hsa hsaVar = (hsa) this.b;
                setMeasuredDimension(hsaVar.g, hsaVar.h);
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
                vg4 vg4Var = ((kb8) this.b).m0;
                if (vg4Var != null) {
                    int width = getWidth();
                    int height = getHeight();
                    ym0 ym0Var = vg4Var.J;
                    if (ym0Var != null) {
                        Matrix matrix2 = ym0Var.v;
                        matrix.invert(matrix2);
                        float f = width;
                        float f2 = height;
                        matrix2.preScale(f, f2);
                        matrix2.postScale(1.0f / f, 1.0f / f2);
                        ym0Var.c(matrix2);
                        vg4Var.b(false, false, false);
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
