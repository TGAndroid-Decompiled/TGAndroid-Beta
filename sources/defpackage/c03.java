package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class c03 extends View {
    public final b03 a;

    public c03(Context context, stb stbVar) {
        super(context);
        setVisibility(8);
        b03 b03Var = new b03(this, true, stbVar);
        this.a = b03Var;
        b03Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        b03 b03Var = this.a;
        float f = b03Var.l;
        if (f != 1.0f && ((i = b03Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (b03Var.h != 0) {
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
