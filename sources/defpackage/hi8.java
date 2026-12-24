package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class hi8 extends mf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final li8 L;

    public hi8(li8 li8Var, Context context) {
        super(context);
        this.L = li8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        li8 li8Var = this.L;
        xv6 xv6Var = li8Var.K;
        if (xv6Var != null && xv6Var.M) {
            z = true;
        } else {
            z = false;
        }
        li8Var.l(z);
    }
}
