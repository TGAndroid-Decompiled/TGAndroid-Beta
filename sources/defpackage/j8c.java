package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class j8c extends l99 {
    public final q8c f3;
    public final t8c g3;

    public j8c(t8c t8cVar, Context context, q8c q8cVar) {
        super(context, null);
        this.g3 = t8cVar;
        this.f3 = q8cVar;
    }

    @Override
    public final boolean H0(float f) {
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
