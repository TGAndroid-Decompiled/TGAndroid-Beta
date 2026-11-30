package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class td0 implements Runnable {
    public final byte a = 0;
    public final yd0 b;
    public final Runnable[] c;
    public final ls5 d;
    public final int e;
    public final hvd[] f;

    public td0(yd0 yd0Var, ls5 ls5Var, Runnable[] runnableArr, int i, hvd[] hvdVarArr) {
        this.b = yd0Var;
        this.d = ls5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = hvdVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                yd0 yd0Var = this.b;
                ls5 ls5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                hvd[] hvdVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = yd0Var.getOrientation();
                    int[] iArr = yd0Var.a;
                    int i2 = ls5Var.a;
                    int i3 = ls5Var.b;
                    Rect d = yd0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    gl.d3(new se(yd0Var, runnableArr, createBitmap, ls5Var, i, hvdVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    gl.d3(new td0(yd0Var, runnableArr, ls5Var, i, hvdVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public td0(yd0 yd0Var, Runnable[] runnableArr, ls5 ls5Var, int i, hvd[] hvdVarArr) {
        this.b = yd0Var;
        this.c = runnableArr;
        this.d = ls5Var;
        this.e = i;
        this.f = hvdVarArr;
    }
}
