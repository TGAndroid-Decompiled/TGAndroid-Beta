package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import org.telegram.ui.Components.s;
public final class iu5 extends TextureView {
    public final byte a;
    public final Object b;

    public iu5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    public final void a() {
        if (dm5.c) {
            dm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate() {
        jt9 jt9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s sVar = (s) obj;
                lnf lnfVar = sVar.U;
                if (lnfVar.u) {
                    lnfVar.invalidateSelf();
                }
                sVar.V();
                sVar.D(false);
                if (!sVar.N0 && (jt9Var = sVar.b0) != null && jt9Var.a == 3) {
                    sVar.N0 = true;
                    try {
                        sVar.L0 = SystemClock.elapsedRealtimeNanos();
                        sVar.d0();
                    } finally {
                        sVar.N0 = false;
                    }
                }
                super.invalidate();
                return;
            case 3:
                a();
                y40 y40Var = ((efb) obj).J0;
                if (y40Var != null) {
                    y40Var.m();
                    return;
                }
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
                rsa rsaVar = (rsa) this.b;
                setMeasuredDimension(rsaVar.g, rsaVar.h);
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
                ci4 ci4Var = ((ge8) this.b).p0;
                if (ci4Var != null) {
                    int width = getWidth();
                    int height = getHeight();
                    sn0 sn0Var = ci4Var.M;
                    if (sn0Var != null) {
                        Matrix matrix2 = sn0Var.v;
                        matrix.invert(matrix2);
                        float f = width;
                        float f2 = height;
                        matrix2.preScale(f, f2);
                        matrix2.postScale(1.0f / f, 1.0f / f2);
                        sn0Var.c(matrix2);
                        ci4Var.b(false, false, false);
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

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                if (dm5.c) {
                    dm5.b.add(this);
                    return;
                } else {
                    super.invalidate(i, i2, i3, i4);
                    return;
                }
            default:
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
