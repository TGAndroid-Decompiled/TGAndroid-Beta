package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class s03 extends View {
    public final r03 a;

    public s03(Context context, k0c k0cVar) {
        super(context);
        setVisibility(8);
        r03 r03Var = new r03(k0cVar, this, true);
        this.a = r03Var;
        r03Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        r03 r03Var = this.a;
        float f = r03Var.k;
        if (f != 1.0f && ((i = r03Var.c) == 0 || i == 1)) {
            if (i == 0) {
                return f;
            }
            return 1.0f - f;
        } else if (r03Var.g != 0) {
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
