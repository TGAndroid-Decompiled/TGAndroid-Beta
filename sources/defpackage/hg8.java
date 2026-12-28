package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class hg8 extends cg0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final lg8 O;

    public hg8(lg8 lg8Var, Context context) {
        super(context);
        this.O = lg8Var;
        this.K = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        lg8 lg8Var = this.O;
        uu6 uu6Var = lg8Var.N;
        if (uu6Var != null && uu6Var.M) {
            z = true;
        } else {
            z = false;
        }
        lg8Var.l(z);
    }
}
