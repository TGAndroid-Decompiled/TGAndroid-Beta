package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ct7 extends wd4 {
    public final int F;
    public final ko0 G;

    public ct7(ko0 ko0Var, Context context, it7 it7Var, ayb aybVar, ki7 ki7Var, int i) {
        super(context, it7Var, aybVar, ki7Var);
        this.G = ko0Var;
        this.F = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((nt7) this.G.c).X0(this.F) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
