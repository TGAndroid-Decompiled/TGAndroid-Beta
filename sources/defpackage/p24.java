package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class p24 extends o24 {
    public final q24 S;

    public p24(q24 q24Var, Context context, int i) {
        super(q24Var.s, context, i);
        this.S = q24Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
