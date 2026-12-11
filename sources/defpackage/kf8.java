package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class kf8 extends lf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final of8 L;

    public kf8(of8 of8Var, Context context) {
        super(context);
        this.L = of8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        of8 of8Var = this.L;
        vt6 vt6Var = of8Var.I;
        if (vt6Var != null && vt6Var.M) {
            z = true;
        } else {
            z = false;
        }
        of8Var.i(z);
    }
}
