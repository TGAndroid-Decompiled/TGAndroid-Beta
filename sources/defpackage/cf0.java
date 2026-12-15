package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class cf0 implements Runnable {
    public final byte a = 0;
    public final hf0 b;
    public final Runnable[] c;
    public final sx5 d;
    public final int e;
    public final h3e[] f;

    public cf0(hf0 hf0Var, sx5 sx5Var, Runnable[] runnableArr, int i, h3e[] h3eVarArr) {
        this.b = hf0Var;
        this.d = sx5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = h3eVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hf0 hf0Var = this.b;
                sx5 sx5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                h3e[] h3eVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = hf0Var.getOrientation();
                    int[] iArr = hf0Var.a;
                    int i2 = sx5Var.a;
                    int i3 = sx5Var.b;
                    Rect d = hf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    bm.f3(new of(hf0Var, runnableArr, createBitmap, sx5Var, i, h3eVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    bm.f3(new cf0(hf0Var, runnableArr, sx5Var, i, h3eVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public cf0(hf0 hf0Var, Runnable[] runnableArr, sx5 sx5Var, int i, h3e[] h3eVarArr) {
        this.b = hf0Var;
        this.c = runnableArr;
        this.d = sx5Var;
        this.e = i;
        this.f = h3eVarArr;
    }
}
