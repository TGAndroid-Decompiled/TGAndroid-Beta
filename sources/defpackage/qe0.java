package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class qe0 implements Runnable {
    public final byte a = 0;
    public final ve0 b;
    public final Runnable[] c;
    public final gv5 d;
    public final int e;
    public final kzd[] f;

    public qe0(ve0 ve0Var, gv5 gv5Var, Runnable[] runnableArr, int i, kzd[] kzdVarArr) {
        this.b = ve0Var;
        this.d = gv5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = kzdVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ve0 ve0Var = this.b;
                gv5 gv5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                kzd[] kzdVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = ve0Var.getOrientation();
                    int[] iArr = ve0Var.a;
                    int i2 = gv5Var.a;
                    int i3 = gv5Var.b;
                    Rect d = ve0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    ol.d3(new af(ve0Var, runnableArr, createBitmap, gv5Var, i, kzdVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    ol.d3(new qe0(ve0Var, runnableArr, gv5Var, i, kzdVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public qe0(ve0 ve0Var, Runnable[] runnableArr, gv5 gv5Var, int i, kzd[] kzdVarArr) {
        this.b = ve0Var;
        this.c = runnableArr;
        this.d = gv5Var;
        this.e = i;
        this.f = kzdVarArr;
    }
}
