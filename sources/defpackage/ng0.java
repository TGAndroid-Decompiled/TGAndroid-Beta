package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class ng0 implements Runnable {
    public final byte a = 0;
    public final sg0 b;
    public final Runnable[] c;
    public final h46 d;
    public final int e;
    public final dhe[] f;

    public ng0(sg0 sg0Var, h46 h46Var, Runnable[] runnableArr, int i, dhe[] dheVarArr) {
        this.b = sg0Var;
        this.d = h46Var;
        this.c = runnableArr;
        this.e = i;
        this.f = dheVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                sg0 sg0Var = this.b;
                h46 h46Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                dhe[] dheVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = sg0Var.getOrientation();
                    int[] iArr = sg0Var.a;
                    int i2 = h46Var.a;
                    int i3 = h46Var.b;
                    Rect d = sg0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    cn.g3(new pg(sg0Var, runnableArr, createBitmap, h46Var, i, dheVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    cn.g3(new ng0(sg0Var, runnableArr, h46Var, i, dheVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public ng0(sg0 sg0Var, Runnable[] runnableArr, h46 h46Var, int i, dhe[] dheVarArr) {
        this.b = sg0Var;
        this.c = runnableArr;
        this.d = h46Var;
        this.e = i;
        this.f = dheVarArr;
    }
}
