package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class et7 extends wd4 {
    public final int F;
    public final ko0 G;

    public et7(ko0 ko0Var, Context context, kt7 kt7Var, cyb cybVar, mi7 mi7Var, int i) {
        super(context, kt7Var, cybVar, mi7Var);
        this.G = ko0Var;
        this.F = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((pt7) this.G.c).X0(this.F) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
