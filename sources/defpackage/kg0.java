package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class kg0 implements Runnable {
    public final byte a = 0;
    public final pg0 b;
    public final Runnable[] c;
    public final z36 d;
    public final int e;
    public final k0g[] f;

    public kg0(pg0 pg0Var, z36 z36Var, Runnable[] runnableArr, int i, k0g[] k0gVarArr) {
        this.b = pg0Var;
        this.d = z36Var;
        this.c = runnableArr;
        this.e = i;
        this.f = k0gVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pg0 pg0Var = this.b;
                z36 z36Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                k0g[] k0gVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = pg0Var.getOrientation();
                    int[] iArr = pg0Var.a;
                    int i2 = z36Var.a;
                    int i3 = z36Var.b;
                    Rect d = pg0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    an.h3(new og(pg0Var, runnableArr, createBitmap, z36Var, i, k0gVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    an.h3(new kg0(pg0Var, runnableArr, z36Var, i, k0gVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public kg0(pg0 pg0Var, Runnable[] runnableArr, z36 z36Var, int i, k0g[] k0gVarArr) {
        this.b = pg0Var;
        this.c = runnableArr;
        this.d = z36Var;
        this.e = i;
        this.f = k0gVarArr;
    }
}
