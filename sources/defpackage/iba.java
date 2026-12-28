package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class iba implements GestureDetector.OnGestureListener {
    public final dca a;

    public iba(dca dcaVar) {
        this.a = dcaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        dca dcaVar = this.a;
        dcaVar.d.abortAnimation();
        ValueAnimator valueAnimator = dcaVar.Q;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            dcaVar.Q.cancel();
            dcaVar.Q = null;
        }
        dcaVar.P = false;
        dcaVar.S.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        dca dcaVar = this.a;
        dcaVar.d.fling((int) dcaVar.e, 0, (int) (-f), 0, (int) dcaVar.f, (int) dcaVar.h, 0, 0);
        dcaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        dca dcaVar = this.a;
        float f3 = dcaVar.e + f;
        dcaVar.e = f3;
        float f4 = dcaVar.f;
        if (f3 < f4) {
            dcaVar.e = f4;
            f3 = f4;
        }
        float f5 = dcaVar.h;
        if (f3 > f5) {
            dcaVar.e = f5;
        }
        dcaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        dca dcaVar = this.a;
        ArrayList arrayList = dcaVar.K;
        for (int i = 0; i < arrayList.size(); i++) {
            jba jbaVar = (jba) arrayList.get(i);
            if (((jba) arrayList.get(i)).a.T0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = dcaVar.O;
                int i3 = jbaVar.b;
                if (i2 != i3) {
                    dcaVar.c(i3, true, false);
                } else {
                    dcaVar.R.k(false);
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
