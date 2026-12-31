package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class my2 extends View {
    public final ly2 a;

    public my2(Context context, wue wueVar) {
        super(context);
        setVisibility(8);
        ly2 ly2Var = new ly2(wueVar, this, true);
        this.a = ly2Var;
        ly2Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        ly2 ly2Var = this.a;
        float f = ly2Var.k;
        if (f != 1.0f && ((i = ly2Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (ly2Var.g != 0) {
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
