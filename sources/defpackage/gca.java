package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class gca implements GestureDetector.OnGestureListener {
    public final bda a;

    public gca(bda bdaVar) {
        this.a = bdaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        bda bdaVar = this.a;
        bdaVar.d.abortAnimation();
        ValueAnimator valueAnimator = bdaVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            bdaVar.N.cancel();
            bdaVar.N = null;
        }
        bdaVar.M = false;
        bdaVar.P.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        bda bdaVar = this.a;
        bdaVar.d.fling((int) bdaVar.e, 0, (int) (-f), 0, (int) bdaVar.f, (int) bdaVar.h, 0, 0);
        bdaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        bda bdaVar = this.a;
        float f3 = bdaVar.e + f;
        bdaVar.e = f3;
        float f4 = bdaVar.f;
        if (f3 < f4) {
            bdaVar.e = f4;
            f3 = f4;
        }
        float f5 = bdaVar.h;
        if (f3 > f5) {
            bdaVar.e = f5;
        }
        bdaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        bda bdaVar = this.a;
        ArrayList arrayList = bdaVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            hca hcaVar = (hca) arrayList.get(i);
            if (((hca) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = bdaVar.L;
                int i3 = hcaVar.b;
                if (i2 != i3) {
                    bdaVar.c(i3, true, false);
                } else {
                    bdaVar.O.k(false);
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
