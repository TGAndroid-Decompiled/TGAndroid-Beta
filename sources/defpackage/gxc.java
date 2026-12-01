package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class gxc extends en3 {
    public final ixc M;

    public gxc(ixc ixcVar, Context context) {
        super(context);
        this.M = ixcVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
