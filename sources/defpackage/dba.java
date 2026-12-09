package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class dba implements GestureDetector.OnGestureListener {
    public final yba a;

    public dba(yba ybaVar) {
        this.a = ybaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        yba ybaVar = this.a;
        ybaVar.d.abortAnimation();
        ValueAnimator valueAnimator = ybaVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ybaVar.N.cancel();
            ybaVar.N = null;
        }
        ybaVar.M = false;
        ybaVar.P.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        yba ybaVar = this.a;
        ybaVar.d.fling((int) ybaVar.e, 0, (int) (-f), 0, (int) ybaVar.f, (int) ybaVar.h, 0, 0);
        ybaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        yba ybaVar = this.a;
        float f3 = ybaVar.e + f;
        ybaVar.e = f3;
        float f4 = ybaVar.f;
        if (f3 < f4) {
            ybaVar.e = f4;
            f3 = f4;
        }
        float f5 = ybaVar.h;
        if (f3 > f5) {
            ybaVar.e = f5;
        }
        ybaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        yba ybaVar = this.a;
        ArrayList arrayList = ybaVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            eba ebaVar = (eba) arrayList.get(i);
            if (((eba) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = ybaVar.L;
                int i3 = ebaVar.b;
                if (i2 != i3) {
                    ybaVar.c(i3, true, false);
                } else {
                    ybaVar.O.k(false);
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
