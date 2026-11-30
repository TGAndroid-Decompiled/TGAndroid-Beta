package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class fob extends tu3 {
    public final hob i2;

    public fob(hob hobVar, Context context) {
        super(context);
        this.i2 = hobVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        p44 p44Var = this.i2.J;
        if (p44Var != null && p44Var.getVisibility() == 0) {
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
