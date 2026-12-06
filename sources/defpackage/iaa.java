package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class iaa implements GestureDetector.OnGestureListener {
    public final eba a;

    public iaa(eba ebaVar) {
        this.a = ebaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        eba ebaVar = this.a;
        ebaVar.d.abortAnimation();
        ValueAnimator valueAnimator = ebaVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ebaVar.N.cancel();
            ebaVar.N = null;
        }
        ebaVar.M = false;
        ebaVar.P.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        eba ebaVar = this.a;
        ebaVar.d.fling((int) ebaVar.e, 0, (int) (-f), 0, (int) ebaVar.f, (int) ebaVar.h, 0, 0);
        ebaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        eba ebaVar = this.a;
        float f3 = ebaVar.e + f;
        ebaVar.e = f3;
        float f4 = ebaVar.f;
        if (f3 < f4) {
            ebaVar.e = f4;
            f3 = f4;
        }
        float f5 = ebaVar.h;
        if (f3 > f5) {
            ebaVar.e = f5;
        }
        ebaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        eba ebaVar = this.a;
        ArrayList arrayList = ebaVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            jaa jaaVar = (jaa) arrayList.get(i);
            if (((jaa) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = ebaVar.L;
                int i3 = jaaVar.b;
                if (i2 != i3) {
                    ebaVar.c(i3, true, false);
                } else {
                    ebaVar.O.k(false);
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
