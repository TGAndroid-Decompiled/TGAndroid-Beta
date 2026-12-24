package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class tic extends bi9 {
    public final ajc f3;
    public final djc g3;

    public tic(djc djcVar, Context context, ajc ajcVar) {
        super(context, null);
        this.g3 = djcVar;
        this.f3 = ajcVar;
    }

    @Override
    public final boolean L0(float f) {
        if (f >= bm.M(58.0f) + this.g3.F) {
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
