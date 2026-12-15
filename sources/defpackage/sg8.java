package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class sg8 extends mf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final wg8 L;

    public sg8(wg8 wg8Var, Context context) {
        super(context);
        this.L = wg8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        wg8 wg8Var = this.L;
        wu6 wu6Var = wg8Var.K;
        if (wu6Var != null && wu6Var.M) {
            z = true;
        } else {
            z = false;
        }
        wg8Var.l(z);
    }
}
