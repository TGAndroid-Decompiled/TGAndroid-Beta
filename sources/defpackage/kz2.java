package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class kz2 extends View {
    public final jz2 a;

    public kz2(Context context, wqb wqbVar) {
        super(context);
        setVisibility(8);
        jz2 jz2Var = new jz2(this, true, wqbVar);
        this.a = jz2Var;
        jz2Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        jz2 jz2Var = this.a;
        float f = jz2Var.l;
        if (f != 1.0f && ((i = jz2Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (jz2Var.h != 0) {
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
