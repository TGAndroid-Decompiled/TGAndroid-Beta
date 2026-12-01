package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import org.telegram.ui.Components.r;
public final class ut5 extends TextureView {
    public final byte a;
    public final Object b;

    public ut5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        cu9 cu9Var;
        switch (this.a) {
            case 0:
                r rVar = (r) this.b;
                if (!rVar.K0 && (cu9Var = rVar.S) != null && cu9Var.a == 3) {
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
                lua luaVar = (lua) this.b;
                setMeasuredDimension(luaVar.g, luaVar.h);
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
                qh4 qh4Var = ((md8) this.b).m0;
                if (qh4Var != null) {
                    int width = getWidth();
                    int height = getHeight();
                    jm0 jm0Var = qh4Var.J;
                    if (jm0Var != null) {
                        Matrix matrix2 = jm0Var.v;
                        matrix.invert(matrix2);
                        float f = width;
                        float f2 = height;
                        matrix2.preScale(f, f2);
                        matrix2.postScale(1.0f / f, 1.0f / f2);
                        jm0Var.c(matrix2);
                        qh4Var.b(false, false, false);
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
