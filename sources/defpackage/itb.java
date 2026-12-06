package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class itb extends uw3 {
    public final ktb i2;

    public itb(ktb ktbVar, Context context) {
        super(context);
        this.i2 = ktbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        m64 m64Var = this.i2.J;
        if (m64Var != null && m64Var.getVisibility() == 0) {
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
