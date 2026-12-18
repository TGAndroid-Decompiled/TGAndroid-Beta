package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class a23 extends View {
    public final z13 a;

    public a23(Context context, f6c f6cVar) {
        super(context);
        setVisibility(8);
        z13 z13Var = new z13(f6cVar, this, true);
        this.a = z13Var;
        z13Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        z13 z13Var = this.a;
        float f = z13Var.k;
        if (f != 1.0f && ((i = z13Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (z13Var.g != 0) {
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
