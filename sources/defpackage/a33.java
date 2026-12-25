package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class a33 extends View {
    public final z23 a;

    public a33(Context context, z6c z6cVar) {
        super(context);
        setVisibility(8);
        z23 z23Var = new z23(z6cVar, this, true);
        this.a = z23Var;
        z23Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        z23 z23Var = this.a;
        float f = z23Var.k;
        if (f != 1.0f && ((i = z23Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (z23Var.g != 0) {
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
