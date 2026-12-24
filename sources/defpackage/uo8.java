package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class uo8 extends yg0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final yo8 O;

    public uo8(yo8 yo8Var, Context context) {
        super(context);
        this.O = yo8Var;
        this.K = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        yo8 yo8Var = this.O;
        a27 a27Var = yo8Var.N;
        if (a27Var != null && a27Var.M) {
            z = true;
        } else {
            z = false;
        }
        yo8Var.l(z);
    }
}
