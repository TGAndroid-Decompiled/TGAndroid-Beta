package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class py2 extends View {
    public final oy2 a;

    public py2(Context context, trb trbVar) {
        super(context);
        setVisibility(8);
        oy2 oy2Var = new oy2(this, true, trbVar);
        this.a = oy2Var;
        oy2Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        oy2 oy2Var = this.a;
        float f = oy2Var.l;
        if (f != 1.0f && ((i = oy2Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (oy2Var.h != 0) {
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
