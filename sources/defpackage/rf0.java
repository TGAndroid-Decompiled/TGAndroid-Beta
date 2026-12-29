package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class rf0 implements Runnable {
    public final byte a = 0;
    public final wf0 b;
    public final Runnable[] c;
    public final my5 d;
    public final int e;
    public final uug[] f;

    public rf0(wf0 wf0Var, my5 my5Var, Runnable[] runnableArr, int i, uug[] uugVarArr) {
        this.b = wf0Var;
        this.d = my5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = uugVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wf0 wf0Var = this.b;
                my5 my5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                uug[] uugVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = wf0Var.getOrientation();
                    int[] iArr = wf0Var.a;
                    int i2 = my5Var.a;
                    int i3 = my5Var.b;
                    Rect d = wf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    nm.h3(new pg(wf0Var, runnableArr, createBitmap, my5Var, i, uugVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    nm.h3(new rf0(wf0Var, runnableArr, my5Var, i, uugVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public rf0(wf0 wf0Var, Runnable[] runnableArr, my5 my5Var, int i, uug[] uugVarArr) {
        this.b = wf0Var;
        this.c = runnableArr;
        this.d = my5Var;
        this.e = i;
        this.f = uugVarArr;
    }
}
