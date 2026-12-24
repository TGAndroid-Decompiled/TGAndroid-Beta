package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import org.telegram.ui.Components.s;
public final class p36 extends TextureView {
    public final byte a;
    public final Object b;

    public p36(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        e7a e7aVar;
        switch (this.a) {
            case 0:
                s sVar = (s) this.b;
                sVar.S();
                if (!sVar.M0 && (e7aVar = sVar.a0) != null && e7aVar.a == 3) {
                    sVar.M0 = true;
                    try {
                        sVar.K0 = SystemClock.elapsedRealtimeNanos();
                        sVar.a0();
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
                x8b x8bVar = (x8b) this.b;
                setMeasuredDimension(x8bVar.g, x8bVar.h);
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
                ko4 ko4Var = ((wp8) this.b).p0;
                if (ko4Var != null) {
                    int width = getWidth();
                    int height = getHeight();
                    yo0 yo0Var = ko4Var.M;
                    if (yo0Var != null) {
                        Matrix matrix2 = yo0Var.v;
                        matrix.invert(matrix2);
                        float f = width;
                        float f2 = height;
                        matrix2.preScale(f, f2);
                        matrix2.postScale(1.0f / f, 1.0f / f2);
                        yo0Var.c(matrix2);
                        ko4Var.b(false, false, false);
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
