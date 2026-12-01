package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class b8a implements GestureDetector.OnGestureListener {
    public final w8a a;

    public b8a(w8a w8aVar) {
        this.a = w8aVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        w8a w8aVar = this.a;
        w8aVar.d.abortAnimation();
        ValueAnimator valueAnimator = w8aVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            w8aVar.N.cancel();
            w8aVar.N = null;
        }
        w8aVar.M = false;
        w8aVar.P.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        w8a w8aVar = this.a;
        w8aVar.d.fling((int) w8aVar.e, 0, (int) (-f), 0, (int) w8aVar.f, (int) w8aVar.h, 0, 0);
        w8aVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        w8a w8aVar = this.a;
        float f3 = w8aVar.e + f;
        w8aVar.e = f3;
        float f4 = w8aVar.f;
        if (f3 < f4) {
            w8aVar.e = f4;
            f3 = f4;
        }
        float f5 = w8aVar.h;
        if (f3 > f5) {
            w8aVar.e = f5;
        }
        w8aVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        w8a w8aVar = this.a;
        ArrayList arrayList = w8aVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            c8a c8aVar = (c8a) arrayList.get(i);
            if (((c8a) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = w8aVar.L;
                int i3 = c8aVar.b;
                if (i2 != i3) {
                    w8aVar.c(i3, true, false);
                } else {
                    w8aVar.O.k(false);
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
