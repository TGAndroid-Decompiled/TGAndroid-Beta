package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class ng0 implements Runnable {
    public final byte a = 0;
    public final sg0 b;
    public final Runnable[] c;
    public final e46 d;
    public final int e;
    public final vfe[] f;

    public ng0(sg0 sg0Var, e46 e46Var, Runnable[] runnableArr, int i, vfe[] vfeVarArr) {
        this.b = sg0Var;
        this.d = e46Var;
        this.c = runnableArr;
        this.e = i;
        this.f = vfeVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                sg0 sg0Var = this.b;
                e46 e46Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                vfe[] vfeVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = sg0Var.getOrientation();
                    int[] iArr = sg0Var.a;
                    int i2 = e46Var.a;
                    int i3 = e46Var.b;
                    Rect d = sg0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    cn.g3(new pg(sg0Var, runnableArr, createBitmap, e46Var, i, vfeVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    cn.g3(new ng0(sg0Var, runnableArr, e46Var, i, vfeVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public ng0(sg0 sg0Var, Runnable[] runnableArr, e46 e46Var, int i, vfe[] vfeVarArr) {
        this.b = sg0Var;
        this.c = runnableArr;
        this.d = e46Var;
        this.e = i;
        this.f = vfeVarArr;
    }
}
