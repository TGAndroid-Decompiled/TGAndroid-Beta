package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class sla implements GestureDetector.OnGestureListener {
    public final nma a;

    public sla(nma nmaVar) {
        this.a = nmaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        nma nmaVar = this.a;
        nmaVar.d.abortAnimation();
        ValueAnimator valueAnimator = nmaVar.Q;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            nmaVar.Q.cancel();
            nmaVar.Q = null;
        }
        nmaVar.P = false;
        nmaVar.S.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nma nmaVar = this.a;
        nmaVar.d.fling((int) nmaVar.e, 0, (int) (-f), 0, (int) nmaVar.f, (int) nmaVar.h, 0, 0);
        nmaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nma nmaVar = this.a;
        float f3 = nmaVar.e + f;
        nmaVar.e = f3;
        float f4 = nmaVar.f;
        if (f3 < f4) {
            nmaVar.e = f4;
            f3 = f4;
        }
        float f5 = nmaVar.h;
        if (f3 > f5) {
            nmaVar.e = f5;
        }
        nmaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        nma nmaVar = this.a;
        ArrayList arrayList = nmaVar.K;
        for (int i = 0; i < arrayList.size(); i++) {
            tla tlaVar = (tla) arrayList.get(i);
            if (((tla) arrayList.get(i)).a.T0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = nmaVar.O;
                int i3 = tlaVar.b;
                if (i2 != i3) {
                    nmaVar.c(i3, true, false);
                } else {
                    nmaVar.R.k(false);
                }
            }
        }
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
