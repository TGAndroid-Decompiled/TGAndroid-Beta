package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class q5a implements GestureDetector.OnGestureListener {
    public final l6a a;

    public q5a(l6a l6aVar) {
        this.a = l6aVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        l6a l6aVar = this.a;
        l6aVar.d.abortAnimation();
        ValueAnimator valueAnimator = l6aVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            l6aVar.N.cancel();
            l6aVar.N = null;
        }
        l6aVar.M = false;
        l6aVar.P.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        l6a l6aVar = this.a;
        l6aVar.d.fling((int) l6aVar.e, 0, (int) (-f), 0, (int) l6aVar.f, (int) l6aVar.h, 0, 0);
        l6aVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        l6a l6aVar = this.a;
        float f3 = l6aVar.e + f;
        l6aVar.e = f3;
        float f4 = l6aVar.f;
        if (f3 < f4) {
            l6aVar.e = f4;
            f3 = f4;
        }
        float f5 = l6aVar.h;
        if (f3 > f5) {
            l6aVar.e = f5;
        }
        l6aVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        l6a l6aVar = this.a;
        ArrayList arrayList = l6aVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            r5a r5aVar = (r5a) arrayList.get(i);
            if (((r5a) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = l6aVar.L;
                int i3 = r5aVar.b;
                if (i2 != i3) {
                    l6aVar.c(i3, true, false);
                } else {
                    l6aVar.O.k(false);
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
