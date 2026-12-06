package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class d14 extends c14 {
    public final e14 P;

    public d14(e14 e14Var, Context context, int i) {
        super(e14Var.s, context, i);
        this.P = e14Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
