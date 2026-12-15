package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class aca implements GestureDetector.OnGestureListener {
    public final vca a;

    public aca(vca vcaVar) {
        this.a = vcaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        vca vcaVar = this.a;
        vcaVar.d.abortAnimation();
        ValueAnimator valueAnimator = vcaVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            vcaVar.N.cancel();
            vcaVar.N = null;
        }
        vcaVar.M = false;
        vcaVar.P.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        vca vcaVar = this.a;
        vcaVar.d.fling((int) vcaVar.e, 0, (int) (-f), 0, (int) vcaVar.f, (int) vcaVar.h, 0, 0);
        vcaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        vca vcaVar = this.a;
        float f3 = vcaVar.e + f;
        vcaVar.e = f3;
        float f4 = vcaVar.f;
        if (f3 < f4) {
            vcaVar.e = f4;
            f3 = f4;
        }
        float f5 = vcaVar.h;
        if (f3 > f5) {
            vcaVar.e = f5;
        }
        vcaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        vca vcaVar = this.a;
        ArrayList arrayList = vcaVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            bca bcaVar = (bca) arrayList.get(i);
            if (((bca) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = vcaVar.L;
                int i3 = bcaVar.b;
                if (i2 != i3) {
                    vcaVar.c(i3, true, false);
                } else {
                    vcaVar.O.k(false);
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
