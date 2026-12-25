package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class qpc extends un9 {
    public final xpc i3;
    public final aqc j3;

    public qpc(aqc aqcVar, Context context, xpc xpcVar) {
        super(context, null);
        this.j3 = aqcVar;
        this.i3 = xpcVar;
    }

    @Override
    public final boolean L0(float f) {
        if (f >= cn.M(58.0f) + this.j3.I) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.j3.J = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean d = this.i3.d(this, motionEvent);
        if (!super.onInterceptTouchEvent(motionEvent) && !d) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.j3.P != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void requestLayout() {
        if (!this.j3.L) {
            super.requestLayout();
        }
    }
}
