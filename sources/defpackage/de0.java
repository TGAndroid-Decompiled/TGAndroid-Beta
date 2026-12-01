package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class de0 implements Runnable {
    public final byte a = 0;
    public final ie0 b;
    public final Runnable[] c;
    public final lu5 d;
    public final int e;
    public final kyd[] f;

    public de0(ie0 ie0Var, lu5 lu5Var, Runnable[] runnableArr, int i, kyd[] kydVarArr) {
        this.b = ie0Var;
        this.d = lu5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = kydVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ie0 ie0Var = this.b;
                lu5 lu5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                kyd[] kydVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = ie0Var.getOrientation();
                    int[] iArr = ie0Var.a;
                    int i2 = lu5Var.a;
                    int i3 = lu5Var.b;
                    Rect d = ie0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    gl.d3(new se(ie0Var, runnableArr, createBitmap, lu5Var, i, kydVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    gl.d3(new de0(ie0Var, runnableArr, lu5Var, i, kydVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public de0(ie0 ie0Var, Runnable[] runnableArr, lu5 lu5Var, int i, kyd[] kydVarArr) {
        this.b = ie0Var;
        this.c = runnableArr;
        this.d = lu5Var;
        this.e = i;
        this.f = kydVarArr;
    }
}
