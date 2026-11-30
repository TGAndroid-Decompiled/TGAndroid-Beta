package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class q9c extends ra9 {
    public final x9c f3;
    public final aac g3;

    public q9c(aac aacVar, Context context, x9c x9cVar) {
        super(context, null);
        this.g3 = aacVar;
        this.f3 = x9cVar;
    }

    @Override
    public final boolean H0(float f) {
        if (f >= hl.M(58.0f) + this.g3.F) {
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
