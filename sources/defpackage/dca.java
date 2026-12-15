package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class dca implements GestureDetector.OnGestureListener {
    public final yca a;

    public dca(yca ycaVar) {
        this.a = ycaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        yca ycaVar = this.a;
        ycaVar.d.abortAnimation();
        ValueAnimator valueAnimator = ycaVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ycaVar.N.cancel();
            ycaVar.N = null;
        }
        ycaVar.M = false;
        ycaVar.P.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        yca ycaVar = this.a;
        ycaVar.d.fling((int) ycaVar.e, 0, (int) (-f), 0, (int) ycaVar.f, (int) ycaVar.h, 0, 0);
        ycaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        yca ycaVar = this.a;
        float f3 = ycaVar.e + f;
        ycaVar.e = f3;
        float f4 = ycaVar.f;
        if (f3 < f4) {
            ycaVar.e = f4;
            f3 = f4;
        }
        float f5 = ycaVar.h;
        if (f3 > f5) {
            ycaVar.e = f5;
        }
        ycaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        yca ycaVar = this.a;
        ArrayList arrayList = ycaVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            eca ecaVar = (eca) arrayList.get(i);
            if (((eca) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = ycaVar.L;
                int i3 = ecaVar.b;
                if (i2 != i3) {
                    ycaVar.c(i3, true, false);
                } else {
                    ycaVar.O.k(false);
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
