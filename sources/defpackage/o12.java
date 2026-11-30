package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class o12 extends or4 {
    public final s12 L;

    public o12(s12 s12Var, kqb kqbVar, Context context) {
        super(context, kqbVar);
        this.L = s12Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.L.d1(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
