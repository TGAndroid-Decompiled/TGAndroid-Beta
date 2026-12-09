package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class tf8 extends lf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final xf8 L;

    public tf8(xf8 xf8Var, Context context) {
        super(context);
        this.L = xf8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        xf8 xf8Var = this.L;
        hu6 hu6Var = xf8Var.I;
        if (hu6Var != null && hu6Var.M) {
            z = true;
        } else {
            z = false;
        }
        xf8Var.i(z);
    }
}
