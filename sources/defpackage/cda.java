package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class cda implements GestureDetector.OnGestureListener {
    public final xda a;

    public cda(xda xdaVar) {
        this.a = xdaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        xda xdaVar = this.a;
        xdaVar.d.abortAnimation();
        ValueAnimator valueAnimator = xdaVar.Q;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            xdaVar.Q.cancel();
            xdaVar.Q = null;
        }
        xdaVar.P = false;
        xdaVar.S.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        xda xdaVar = this.a;
        xdaVar.d.fling((int) xdaVar.e, 0, (int) (-f), 0, (int) xdaVar.f, (int) xdaVar.h, 0, 0);
        xdaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        xda xdaVar = this.a;
        float f3 = xdaVar.e + f;
        xdaVar.e = f3;
        float f4 = xdaVar.f;
        if (f3 < f4) {
            xdaVar.e = f4;
            f3 = f4;
        }
        float f5 = xdaVar.h;
        if (f3 > f5) {
            xdaVar.e = f5;
        }
        xdaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        xda xdaVar = this.a;
        ArrayList arrayList = xdaVar.K;
        for (int i = 0; i < arrayList.size(); i++) {
            dda ddaVar = (dda) arrayList.get(i);
            if (((dda) arrayList.get(i)).a.T0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = xdaVar.O;
                int i3 = ddaVar.b;
                if (i2 != i3) {
                    xdaVar.c(i3, true, false);
                } else {
                    xdaVar.R.k(false);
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
