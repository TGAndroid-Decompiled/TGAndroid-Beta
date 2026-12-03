package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class rbc extends mc9 {
    public final ybc f3;
    public final bcc g3;

    public rbc(bcc bccVar, Context context, ybc ybcVar) {
        super(context, null);
        this.g3 = bccVar;
        this.f3 = ybcVar;
    }

    @Override
    public final boolean I0(float f) {
        if (f >= pl.M(58.0f) + this.g3.F) {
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
