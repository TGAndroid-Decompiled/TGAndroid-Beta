package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class s54 extends r54 {
    public final t54 S;

    public s54(t54 t54Var, Context context, int i) {
        super(t54Var.s, context, i);
        this.S = t54Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
