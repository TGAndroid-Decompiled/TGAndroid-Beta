package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class cf0 implements Runnable {
    public final byte a = 0;
    public final hf0 b;
    public final Runnable[] c;
    public final xx5 d;
    public final int e;
    public final v3e[] f;

    public cf0(hf0 hf0Var, xx5 xx5Var, Runnable[] runnableArr, int i, v3e[] v3eVarArr) {
        this.b = hf0Var;
        this.d = xx5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = v3eVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hf0 hf0Var = this.b;
                xx5 xx5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                v3e[] v3eVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = hf0Var.getOrientation();
                    int[] iArr = hf0Var.a;
                    int i2 = xx5Var.a;
                    int i3 = xx5Var.b;
                    Rect d = hf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    bm.f3(new of(hf0Var, runnableArr, createBitmap, xx5Var, i, v3eVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    bm.f3(new cf0(hf0Var, runnableArr, xx5Var, i, v3eVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public cf0(hf0 hf0Var, Runnable[] runnableArr, xx5 xx5Var, int i, v3e[] v3eVarArr) {
        this.b = hf0Var;
        this.c = runnableArr;
        this.d = xx5Var;
        this.e = i;
        this.f = v3eVarArr;
    }
}
