package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class b03 extends View {
    public final a03 a;

    public b03(Context context, stb stbVar) {
        super(context);
        setVisibility(8);
        a03 a03Var = new a03(this, true, stbVar);
        this.a = a03Var;
        a03Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        a03 a03Var = this.a;
        float f = a03Var.l;
        if (f != 1.0f && ((i = a03Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (a03Var.h != 0) {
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
