package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class td0 implements Runnable {
    public final byte a = 0;
    public final yd0 b;
    public final Runnable[] c;
    public final ot5 d;
    public final int e;
    public final gxd[] f;

    public td0(yd0 yd0Var, ot5 ot5Var, Runnable[] runnableArr, int i, gxd[] gxdVarArr) {
        this.b = yd0Var;
        this.d = ot5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = gxdVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                yd0 yd0Var = this.b;
                ot5 ot5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                gxd[] gxdVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = yd0Var.getOrientation();
                    int[] iArr = yd0Var.a;
                    int i2 = ot5Var.a;
                    int i3 = ot5Var.b;
                    Rect d = yd0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    hl.d3(new te(yd0Var, runnableArr, createBitmap, ot5Var, i, gxdVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    hl.d3(new td0(yd0Var, runnableArr, ot5Var, i, gxdVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public td0(yd0 yd0Var, Runnable[] runnableArr, ot5 ot5Var, int i, gxd[] gxdVarArr) {
        this.b = yd0Var;
        this.c = runnableArr;
        this.d = ot5Var;
        this.e = i;
        this.f = gxdVarArr;
    }
}
