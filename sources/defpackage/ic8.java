package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class ic8 extends ne0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final mc8 L;

    public ic8(mc8 mc8Var, Context context) {
        super(context);
        this.L = mc8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        mc8 mc8Var = this.L;
        sr6 sr6Var = mc8Var.I;
        if (sr6Var != null && sr6Var.M) {
            z = true;
        } else {
            z = false;
        }
        mc8Var.i(z);
    }
}
