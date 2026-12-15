package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class qg8 extends mf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final ug8 L;

    public qg8(ug8 ug8Var, Context context) {
        super(context);
        this.L = ug8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        ug8 ug8Var = this.L;
        uu6 uu6Var = ug8Var.K;
        if (uu6Var != null && uu6Var.M) {
            z = true;
        } else {
            z = false;
        }
        ug8Var.l(z);
    }
}
