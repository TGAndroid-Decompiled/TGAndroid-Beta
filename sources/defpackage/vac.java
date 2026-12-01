package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class vac extends tb9 {
    public final cbc f3;
    public final fbc g3;

    public vac(fbc fbcVar, Context context, cbc cbcVar) {
        super(context, null);
        this.g3 = fbcVar;
        this.f3 = cbcVar;
    }

    @Override
    public final boolean I0(float f) {
        if (f >= gl.M(58.0f) + this.g3.F) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.g3.G = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean d = this.f3.d(this, motionEvent);
        if (!super.onInterceptTouchEvent(motionEvent) && !d) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.g3.M != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void requestLayout() {
        if (!this.g3.I) {
            super.requestLayout();
        }
    }
}
