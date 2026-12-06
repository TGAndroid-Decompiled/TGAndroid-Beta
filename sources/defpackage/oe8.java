package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class oe8 extends gf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final se8 L;

    public oe8(se8 se8Var, Context context) {
        super(context);
        this.L = se8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        se8 se8Var = this.L;
        ct6 ct6Var = se8Var.I;
        if (ct6Var != null && ct6Var.M) {
            z = true;
        } else {
            z = false;
        }
        se8Var.i(z);
    }
}
