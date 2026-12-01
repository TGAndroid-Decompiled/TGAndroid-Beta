package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class fc8 extends ne0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final jc8 L;

    public fc8(jc8 jc8Var, Context context) {
        super(context);
        this.L = jc8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        jc8 jc8Var = this.L;
        rr6 rr6Var = jc8Var.I;
        if (rr6Var != null && rr6Var.M) {
            z = true;
        } else {
            z = false;
        }
        jc8Var.i(z);
    }
}
