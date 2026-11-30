package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class npb extends wu3 {
    public final ppb i2;

    public npb(ppb ppbVar, Context context) {
        super(context);
        this.i2 = ppbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        s44 s44Var = this.i2.J;
        if (s44Var != null && s44Var.getVisibility() == 0) {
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
