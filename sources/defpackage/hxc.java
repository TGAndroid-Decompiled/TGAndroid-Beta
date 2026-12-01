package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class hxc extends dn3 {
    public final jxc M;

    public hxc(jxc jxcVar, Context context) {
        super(context);
        this.M = jxcVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
