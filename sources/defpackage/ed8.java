package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class ed8 extends wf0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final id8 O;

    public ed8(id8 id8Var, Context context) {
        super(context);
        this.O = id8Var;
        this.K = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        id8 id8Var = this.O;
        ds6 ds6Var = id8Var.N;
        if (ds6Var != null && ds6Var.M) {
            z = true;
        } else {
            z = false;
        }
        id8Var.l(z);
    }
}
