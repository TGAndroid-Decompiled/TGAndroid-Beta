package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class rf0 implements Runnable {
    public final byte a = 0;
    public final wf0 b;
    public final Runnable[] c;
    public final ly5 d;
    public final int e;
    public final crg[] f;

    public rf0(wf0 wf0Var, ly5 ly5Var, Runnable[] runnableArr, int i, crg[] crgVarArr) {
        this.b = wf0Var;
        this.d = ly5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = crgVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wf0 wf0Var = this.b;
                ly5 ly5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                crg[] crgVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = wf0Var.getOrientation();
                    int[] iArr = wf0Var.a;
                    int i2 = ly5Var.a;
                    int i3 = ly5Var.b;
                    Rect d = wf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    nm.h3(new pg(wf0Var, runnableArr, createBitmap, ly5Var, i, crgVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    nm.h3(new rf0(wf0Var, runnableArr, ly5Var, i, crgVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public rf0(wf0 wf0Var, Runnable[] runnableArr, ly5 ly5Var, int i, crg[] crgVarArr) {
        this.b = wf0Var;
        this.c = runnableArr;
        this.d = ly5Var;
        this.e = i;
        this.f = crgVarArr;
    }
}
