package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class i03 extends View {
    public final h03 a;

    public i03(Context context, ewb ewbVar) {
        super(context);
        setVisibility(8);
        h03 h03Var = new h03(this, true, ewbVar);
        this.a = h03Var;
        h03Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        h03 h03Var = this.a;
        float f = h03Var.l;
        if (f != 1.0f && ((i = h03Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (h03Var.h != 0) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.a(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.d(getMeasuredHeight(), getMeasuredWidth());
    }

    public void setGravity(int i) {
        this.a.z = i;
    }

    public void setReverse(boolean z) {
        this.a.C = z;
    }
}
