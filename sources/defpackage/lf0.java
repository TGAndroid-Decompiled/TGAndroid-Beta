package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class lf0 implements Runnable {
    public final byte a = 0;
    public final qf0 b;
    public final Runnable[] c;
    public final cv5 d;
    public final int e;
    public final p2h[] f;

    public lf0(qf0 qf0Var, cv5 cv5Var, Runnable[] runnableArr, int i, p2h[] p2hVarArr) {
        this.b = qf0Var;
        this.d = cv5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = p2hVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qf0 qf0Var = this.b;
                cv5 cv5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                p2h[] p2hVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = qf0Var.getOrientation();
                    int[] iArr = qf0Var.a;
                    int i2 = cv5Var.a;
                    int i3 = cv5Var.b;
                    Rect d = qf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    pm.h3(new rg(qf0Var, runnableArr, createBitmap, cv5Var, i, p2hVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    pm.h3(new lf0(qf0Var, runnableArr, cv5Var, i, p2hVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public lf0(qf0 qf0Var, Runnable[] runnableArr, cv5 cv5Var, int i, p2h[] p2hVarArr) {
        this.b = qf0Var;
        this.c = runnableArr;
        this.d = cv5Var;
        this.e = i;
        this.f = p2hVarArr;
    }
}
