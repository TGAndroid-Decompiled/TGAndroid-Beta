package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class in8 extends xf0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final mn8 O;

    public in8(mn8 mn8Var, Context context) {
        super(context);
        this.O = mn8Var;
        this.K = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        mn8 mn8Var = this.O;
        p07 p07Var = mn8Var.N;
        if (p07Var != null && p07Var.M) {
            z = true;
        } else {
            z = false;
        }
        mn8Var.l(z);
    }
}
