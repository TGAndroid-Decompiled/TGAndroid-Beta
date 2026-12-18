package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class uoc extends bn9 {
    public final bpc j3;
    public final epc k3;

    public uoc(epc epcVar, Context context, bpc bpcVar) {
        super(context, null);
        this.k3 = epcVar;
        this.j3 = bpcVar;
    }

    @Override
    public final boolean K0(float f) {
        if (f >= cm.M(58.0f) + this.k3.I) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.k3.J = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean d = this.j3.d(this, motionEvent);
        if (!super.onInterceptTouchEvent(motionEvent) && !d) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.k3.P != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void requestLayout() {
        if (!this.k3.L) {
            super.requestLayout();
        }
    }
}
