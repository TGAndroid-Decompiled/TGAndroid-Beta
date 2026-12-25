package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class un8 extends yg0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final yn8 O;

    public un8(yn8 yn8Var, Context context) {
        super(context);
        this.O = yn8Var;
        this.K = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        yn8 yn8Var = this.O;
        l17 l17Var = yn8Var.N;
        if (l17Var != null && l17Var.M) {
            z = true;
        } else {
            z = false;
        }
        yn8Var.l(z);
    }
}
