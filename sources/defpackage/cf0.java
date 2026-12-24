package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class cf0 implements Runnable {
    public final byte a = 0;
    public final hf0 b;
    public final Runnable[] c;
    public final iy5 d;
    public final int e;
    public final z6e[] f;

    public cf0(hf0 hf0Var, iy5 iy5Var, Runnable[] runnableArr, int i, z6e[] z6eVarArr) {
        this.b = hf0Var;
        this.d = iy5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = z6eVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hf0 hf0Var = this.b;
                iy5 iy5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                z6e[] z6eVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = hf0Var.getOrientation();
                    int[] iArr = hf0Var.a;
                    int i2 = iy5Var.a;
                    int i3 = iy5Var.b;
                    Rect d = hf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    bm.g3(new of(hf0Var, runnableArr, createBitmap, iy5Var, i, z6eVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    bm.g3(new cf0(hf0Var, runnableArr, iy5Var, i, z6eVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public cf0(hf0 hf0Var, Runnable[] runnableArr, iy5 iy5Var, int i, z6e[] z6eVarArr) {
        this.b = hf0Var;
        this.c = runnableArr;
        this.d = iy5Var;
        this.e = i;
        this.f = z6eVarArr;
    }
}
