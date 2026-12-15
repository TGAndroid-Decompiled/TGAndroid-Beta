package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class pg8 extends mf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final tg8 L;

    public pg8(tg8 tg8Var, Context context) {
        super(context);
        this.L = tg8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        tg8 tg8Var = this.L;
        tu6 tu6Var = tg8Var.K;
        if (tu6Var != null && tu6Var.M) {
            z = true;
        } else {
            z = false;
        }
        tg8Var.l(z);
    }
}
