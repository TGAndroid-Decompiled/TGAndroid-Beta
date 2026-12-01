package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class jc8 extends ne0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final nc8 L;

    public jc8(nc8 nc8Var, Context context) {
        super(context);
        this.L = nc8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        nc8 nc8Var = this.L;
        rr6 rr6Var = nc8Var.I;
        if (rr6Var != null && rr6Var.M) {
            z = true;
        } else {
            z = false;
        }
        nc8Var.i(z);
    }
}
