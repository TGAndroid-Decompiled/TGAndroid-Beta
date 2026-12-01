package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class tqb extends vv3 {
    public final vqb i2;

    public tqb(vqb vqbVar, Context context) {
        super(context);
        this.i2 = vqbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        o54 o54Var = this.i2.J;
        if (o54Var != null && o54Var.getVisibility() == 0) {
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
