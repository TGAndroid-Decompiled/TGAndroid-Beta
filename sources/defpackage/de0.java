package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class de0 implements Runnable {
    public final byte a = 0;
    public final ie0 b;
    public final Runnable[] c;
    public final mu5 d;
    public final int e;
    public final jyd[] f;

    public de0(ie0 ie0Var, mu5 mu5Var, Runnable[] runnableArr, int i, jyd[] jydVarArr) {
        this.b = ie0Var;
        this.d = mu5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = jydVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ie0 ie0Var = this.b;
                mu5 mu5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                jyd[] jydVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = ie0Var.getOrientation();
                    int[] iArr = ie0Var.a;
                    int i2 = mu5Var.a;
                    int i3 = mu5Var.b;
                    Rect d = ie0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    gl.d3(new se(ie0Var, runnableArr, createBitmap, mu5Var, i, jydVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    gl.d3(new de0(ie0Var, runnableArr, mu5Var, i, jydVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public de0(ie0 ie0Var, Runnable[] runnableArr, mu5 mu5Var, int i, jyd[] jydVarArr) {
        this.b = ie0Var;
        this.c = runnableArr;
        this.d = mu5Var;
        this.e = i;
        this.f = jydVarArr;
    }
}
