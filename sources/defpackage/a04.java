package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class a04 extends zz3 {
    public final b04 P;

    public a04(b04 b04Var, Context context, int i) {
        super(b04Var.s, context, i);
        this.P = b04Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
