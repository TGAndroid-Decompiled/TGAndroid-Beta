package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class eca implements GestureDetector.OnGestureListener {
    public final zca a;

    public eca(zca zcaVar) {
        this.a = zcaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        zca zcaVar = this.a;
        zcaVar.d.abortAnimation();
        ValueAnimator valueAnimator = zcaVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            zcaVar.N.cancel();
            zcaVar.N = null;
        }
        zcaVar.M = false;
        zcaVar.P.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        zca zcaVar = this.a;
        zcaVar.d.fling((int) zcaVar.e, 0, (int) (-f), 0, (int) zcaVar.f, (int) zcaVar.h, 0, 0);
        zcaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        zca zcaVar = this.a;
        float f3 = zcaVar.e + f;
        zcaVar.e = f3;
        float f4 = zcaVar.f;
        if (f3 < f4) {
            zcaVar.e = f4;
            f3 = f4;
        }
        float f5 = zcaVar.h;
        if (f3 > f5) {
            zcaVar.e = f5;
        }
        zcaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        zca zcaVar = this.a;
        ArrayList arrayList = zcaVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            fca fcaVar = (fca) arrayList.get(i);
            if (((fca) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = zcaVar.L;
                int i3 = fcaVar.b;
                if (i2 != i3) {
                    zcaVar.c(i3, true, false);
                } else {
                    zcaVar.O.k(false);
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
