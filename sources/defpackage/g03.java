package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class g03 extends View {
    public final f03 a;

    public g03(Context context, nvb nvbVar) {
        super(context);
        setVisibility(8);
        f03 f03Var = new f03(this, true, nvbVar);
        this.a = f03Var;
        f03Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        f03 f03Var = this.a;
        float f = f03Var.l;
        if (f != 1.0f && ((i = f03Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (f03Var.h != 0) {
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
