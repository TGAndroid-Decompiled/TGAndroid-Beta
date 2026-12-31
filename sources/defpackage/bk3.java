package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class bk3 extends ji3 {
    public final jl3 S0;

    public bk3(jl3 jl3Var, Context context, jl3 jl3Var2, int i, int i2) {
        super(context, jl3Var2, i, i2);
        this.S0 = jl3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!jl3.x2(this.S0).D() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
