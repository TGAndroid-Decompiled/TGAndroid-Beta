package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class egc extends gg9 {
    public final lgc g3;
    public final ogc h3;

    public egc(ogc ogcVar, Context context, lgc lgcVar) {
        super(context, null);
        this.h3 = ogcVar;
        this.g3 = lgcVar;
    }

    @Override
    public final boolean K0(float f) {
        if (f >= bm.M(58.0f) + this.h3.F) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.h3.G = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean d = this.g3.d(this, motionEvent);
        if (!super.onInterceptTouchEvent(motionEvent) && !d) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h3.M != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void requestLayout() {
        if (!this.h3.I) {
            super.requestLayout();
        }
    }
}
