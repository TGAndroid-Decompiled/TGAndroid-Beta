package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class qo8 extends vg0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final uo8 O;

    public qo8(uo8 uo8Var, Context context) {
        super(context);
        this.O = uo8Var;
        this.K = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        uo8 uo8Var = this.O;
        t17 t17Var = uo8Var.N;
        if (t17Var != null && t17Var.M) {
            z = true;
        } else {
            z = false;
        }
        uo8Var.l(z);
    }
}
