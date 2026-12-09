package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class l03 extends View {
    public final k03 a;

    public l03(Context context, iwb iwbVar) {
        super(context);
        setVisibility(8);
        k03 k03Var = new k03(this, true, iwbVar);
        this.a = k03Var;
        k03Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        k03 k03Var = this.a;
        float f = k03Var.l;
        if (f != 1.0f && ((i = k03Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (k03Var.h != 0) {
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
