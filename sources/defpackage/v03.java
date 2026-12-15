package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class v03 extends View {
    public final u03 a;

    public v03(Context context, ayb aybVar) {
        super(context);
        setVisibility(8);
        u03 u03Var = new u03(aybVar, this, true);
        this.a = u03Var;
        u03Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        u03 u03Var = this.a;
        float f = u03Var.k;
        if (f != 1.0f && ((i = u03Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (u03Var.g != 0) {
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
