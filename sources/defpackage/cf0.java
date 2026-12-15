package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class cf0 implements Runnable {
    public final byte a = 0;
    public final hf0 b;
    public final Runnable[] c;
    public final ux5 d;
    public final int e;
    public final r3e[] f;

    public cf0(hf0 hf0Var, ux5 ux5Var, Runnable[] runnableArr, int i, r3e[] r3eVarArr) {
        this.b = hf0Var;
        this.d = ux5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = r3eVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hf0 hf0Var = this.b;
                ux5 ux5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                r3e[] r3eVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = hf0Var.getOrientation();
                    int[] iArr = hf0Var.a;
                    int i2 = ux5Var.a;
                    int i3 = ux5Var.b;
                    Rect d = hf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    bm.f3(new of(hf0Var, runnableArr, createBitmap, ux5Var, i, r3eVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    bm.f3(new cf0(hf0Var, runnableArr, ux5Var, i, r3eVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public cf0(hf0 hf0Var, Runnable[] runnableArr, ux5 ux5Var, int i, r3e[] r3eVarArr) {
        this.b = hf0Var;
        this.c = runnableArr;
        this.d = ux5Var;
        this.e = i;
        this.f = r3eVarArr;
    }
}
