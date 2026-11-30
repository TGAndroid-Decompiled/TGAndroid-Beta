package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class ny2 extends View {
    public final my2 a;

    public ny2(Context context, kqb kqbVar) {
        super(context);
        setVisibility(8);
        my2 my2Var = new my2(this, true, kqbVar);
        this.a = my2Var;
        my2Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        my2 my2Var = this.a;
        float f = my2Var.l;
        if (f != 1.0f && ((i = my2Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (my2Var.h != 0) {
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
