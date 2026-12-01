package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class dxc extends dn3 {
    public final fxc M;

    public dxc(fxc fxcVar, Context context) {
        super(context);
        this.M = fxcVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
