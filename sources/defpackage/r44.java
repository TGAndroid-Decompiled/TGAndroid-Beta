package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class r44 extends q44 {
    public final s44 S;

    public r44(s44 s44Var, Context context, int i) {
        super(s44Var.s, context, i);
        this.S = s44Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
