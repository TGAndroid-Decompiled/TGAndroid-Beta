package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class qe0 implements Runnable {
    public final byte a = 0;
    public final ve0 b;
    public final Runnable[] c;
    public final fv5 d;
    public final int e;
    public final jzd[] f;

    public qe0(ve0 ve0Var, fv5 fv5Var, Runnable[] runnableArr, int i, jzd[] jzdVarArr) {
        this.b = ve0Var;
        this.d = fv5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = jzdVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ve0 ve0Var = this.b;
                fv5 fv5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                jzd[] jzdVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = ve0Var.getOrientation();
                    int[] iArr = ve0Var.a;
                    int i2 = fv5Var.a;
                    int i3 = fv5Var.b;
                    Rect d = ve0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    ol.d3(new af(ve0Var, runnableArr, createBitmap, fv5Var, i, jzdVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    ol.d3(new qe0(ve0Var, runnableArr, fv5Var, i, jzdVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public qe0(ve0 ve0Var, Runnable[] runnableArr, fv5 fv5Var, int i, jzd[] jzdVarArr) {
        this.b = ve0Var;
        this.c = runnableArr;
        this.d = fv5Var;
        this.e = i;
        this.f = jzdVarArr;
    }
}
