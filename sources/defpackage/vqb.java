package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class vqb extends uv3 {
    public final xqb i2;

    public vqb(xqb xqbVar, Context context) {
        super(context);
        this.i2 = xqbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        n54 n54Var = this.i2.J;
        if (n54Var != null && n54Var.getVisibility() == 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.i2.m();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.i2.m();
    }
}
