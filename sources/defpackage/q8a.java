package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class q8a implements GestureDetector.OnGestureListener {
    public final l9a a;

    public q8a(l9a l9aVar) {
        this.a = l9aVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        l9a l9aVar = this.a;
        l9aVar.d.abortAnimation();
        ValueAnimator valueAnimator = l9aVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            l9aVar.N.cancel();
            l9aVar.N = null;
        }
        l9aVar.M = false;
        l9aVar.P.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        l9a l9aVar = this.a;
        l9aVar.d.fling((int) l9aVar.e, 0, (int) (-f), 0, (int) l9aVar.f, (int) l9aVar.h, 0, 0);
        l9aVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        l9a l9aVar = this.a;
        float f3 = l9aVar.e + f;
        l9aVar.e = f3;
        float f4 = l9aVar.f;
        if (f3 < f4) {
            l9aVar.e = f4;
            f3 = f4;
        }
        float f5 = l9aVar.h;
        if (f3 > f5) {
            l9aVar.e = f5;
        }
        l9aVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        l9a l9aVar = this.a;
        ArrayList arrayList = l9aVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            r8a r8aVar = (r8a) arrayList.get(i);
            if (((r8a) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = l9aVar.L;
                int i3 = r8aVar.b;
                if (i2 != i3) {
                    l9aVar.c(i3, true, false);
                } else {
                    l9aVar.O.k(false);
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
