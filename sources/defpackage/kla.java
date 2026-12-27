package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class kla implements GestureDetector.OnGestureListener {
    public final fma a;

    public kla(fma fmaVar) {
        this.a = fmaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        fma fmaVar = this.a;
        fmaVar.d.abortAnimation();
        ValueAnimator valueAnimator = fmaVar.Q;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            fmaVar.Q.cancel();
            fmaVar.Q = null;
        }
        fmaVar.P = false;
        fmaVar.S.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        fma fmaVar = this.a;
        fmaVar.d.fling((int) fmaVar.e, 0, (int) (-f), 0, (int) fmaVar.f, (int) fmaVar.h, 0, 0);
        fmaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        fma fmaVar = this.a;
        float f3 = fmaVar.e + f;
        fmaVar.e = f3;
        float f4 = fmaVar.f;
        if (f3 < f4) {
            fmaVar.e = f4;
            f3 = f4;
        }
        float f5 = fmaVar.h;
        if (f3 > f5) {
            fmaVar.e = f5;
        }
        fmaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        fma fmaVar = this.a;
        ArrayList arrayList = fmaVar.K;
        for (int i = 0; i < arrayList.size(); i++) {
            lla llaVar = (lla) arrayList.get(i);
            if (((lla) arrayList.get(i)).a.T0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = fmaVar.O;
                int i3 = llaVar.b;
                if (i2 != i3) {
                    fmaVar.c(i3, true, false);
                } else {
                    fmaVar.R.k(false);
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
