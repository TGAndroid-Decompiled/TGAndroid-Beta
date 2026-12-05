package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class he8 extends bf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final le8 L;

    public he8(le8 le8Var, Context context) {
        super(context);
        this.L = le8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        le8 le8Var = this.L;
        ws6 ws6Var = le8Var.I;
        if (ws6Var != null && ws6Var.M) {
            z = true;
        } else {
            z = false;
        }
        le8Var.i(z);
    }
}
