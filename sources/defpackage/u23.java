package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class u23 extends View {
    public final t23 a;

    public u23(Context context, krd krdVar) {
        super(context);
        setVisibility(8);
        t23 t23Var = new t23(krdVar, this, true);
        this.a = t23Var;
        t23Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        t23 t23Var = this.a;
        float f = t23Var.k;
        if (f != 1.0f && ((i = t23Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (t23Var.g != 0) {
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
        this.a.y = i;
    }

    public void setReverse(boolean z) {
        this.a.B = z;
    }
}
