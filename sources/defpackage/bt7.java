package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class bt7 extends vd4 {
    public final int F;
    public final ko0 G;

    public bt7(ko0 ko0Var, Context context, ht7 ht7Var, yxb yxbVar, ji7 ji7Var, int i) {
        super(context, ht7Var, yxbVar, ji7Var);
        this.G = ko0Var;
        this.F = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((mt7) this.G.c).X0(this.F) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
