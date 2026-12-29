package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class ai8 extends cg0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final ei8 O;

    public ai8(ei8 ei8Var, Context context) {
        super(context);
        this.O = ei8Var;
        this.K = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        ei8 ei8Var = this.O;
        bw6 bw6Var = ei8Var.N;
        if (bw6Var != null && bw6Var.M) {
            z = true;
        } else {
            z = false;
        }
        ei8Var.l(z);
    }
}
