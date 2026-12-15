package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class uvb extends mx3 {
    public final wvb i2;

    public uvb(wvb wvbVar, Context context) {
        super(context);
        this.i2 = wvbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        f74 f74Var = this.i2.J;
        if (f74Var != null && f74Var.getVisibility() == 0) {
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
