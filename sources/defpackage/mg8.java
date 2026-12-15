package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class mg8 extends mf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final qg8 L;

    public mg8(qg8 qg8Var, Context context) {
        super(context);
        this.L = qg8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        qg8 qg8Var = this.L;
        qu6 qu6Var = qg8Var.K;
        if (qu6Var != null && qu6Var.M) {
            z = true;
        } else {
            z = false;
        }
        qg8Var.l(z);
    }
}
