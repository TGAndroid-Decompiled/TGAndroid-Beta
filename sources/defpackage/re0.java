package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class re0 implements Runnable {
    public final byte a = 0;
    public final we0 b;
    public final Runnable[] c;
    public final pv5 d;
    public final int e;
    public final z0e[] f;

    public re0(we0 we0Var, pv5 pv5Var, Runnable[] runnableArr, int i, z0e[] z0eVarArr) {
        this.b = we0Var;
        this.d = pv5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = z0eVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                we0 we0Var = this.b;
                pv5 pv5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                z0e[] z0eVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = we0Var.getOrientation();
                    int[] iArr = we0Var.a;
                    int i2 = pv5Var.a;
                    int i3 = pv5Var.b;
                    Rect d = we0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    pl.e3(new bf(we0Var, runnableArr, createBitmap, pv5Var, i, z0eVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    pl.e3(new re0(we0Var, runnableArr, pv5Var, i, z0eVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public re0(we0 we0Var, Runnable[] runnableArr, pv5 pv5Var, int i, z0e[] z0eVarArr) {
        this.b = we0Var;
        this.c = runnableArr;
        this.d = pv5Var;
        this.e = i;
        this.f = z0eVarArr;
    }
}
