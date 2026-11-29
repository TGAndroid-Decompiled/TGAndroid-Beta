package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class t8c extends u99 {
    public final a9c f3;
    public final e9c g3;

    public t8c(e9c e9cVar, Context context, a9c a9cVar) {
        super(context, null);
        this.g3 = e9cVar;
        this.f3 = a9cVar;
    }

    @Override
    public final boolean G0(float f) {
        if (f >= hm.L(58.0f) + this.g3.F) {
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
