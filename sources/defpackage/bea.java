package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class bea implements GestureDetector.OnGestureListener {
    public final xea a;

    public bea(xea xeaVar) {
        this.a = xeaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        xea xeaVar = this.a;
        xeaVar.d.abortAnimation();
        ValueAnimator valueAnimator = xeaVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            xeaVar.N.cancel();
            xeaVar.N = null;
        }
        xeaVar.M = false;
        xeaVar.P.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        xea xeaVar = this.a;
        xeaVar.d.fling((int) xeaVar.e, 0, (int) (-f), 0, (int) xeaVar.f, (int) xeaVar.h, 0, 0);
        xeaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        xea xeaVar = this.a;
        float f3 = xeaVar.e + f;
        xeaVar.e = f3;
        float f4 = xeaVar.f;
        if (f3 < f4) {
            xeaVar.e = f4;
            f3 = f4;
        }
        float f5 = xeaVar.h;
        if (f3 > f5) {
            xeaVar.e = f5;
        }
        xeaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        xea xeaVar = this.a;
        ArrayList arrayList = xeaVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            cea ceaVar = (cea) arrayList.get(i);
            if (((cea) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = xeaVar.L;
                int i3 = ceaVar.b;
                if (i2 != i3) {
                    xeaVar.c(i3, true, false);
                } else {
                    xeaVar.O.k(false);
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
