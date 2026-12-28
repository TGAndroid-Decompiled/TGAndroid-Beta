package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class o24 extends n24 {
    public final p24 S;

    public o24(p24 p24Var, Context context, int i) {
        super(p24Var.s, context, i);
        this.S = p24Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
