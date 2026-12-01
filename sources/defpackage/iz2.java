package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class iz2 extends View {
    public final hz2 a;

    public iz2(Context context, ysb ysbVar) {
        super(context);
        setVisibility(8);
        hz2 hz2Var = new hz2(this, true, ysbVar);
        this.a = hz2Var;
        hz2Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        hz2 hz2Var = this.a;
        float f = hz2Var.l;
        if (f != 1.0f && ((i = hz2Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (hz2Var.h != 0) {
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
