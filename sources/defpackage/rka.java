package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class rka implements GestureDetector.OnGestureListener {
    public final nla a;

    public rka(nla nlaVar) {
        this.a = nlaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        nla nlaVar = this.a;
        nlaVar.d.abortAnimation();
        ValueAnimator valueAnimator = nlaVar.Q;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            nlaVar.Q.cancel();
            nlaVar.Q = null;
        }
        nlaVar.P = false;
        nlaVar.S.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nla nlaVar = this.a;
        nlaVar.d.fling((int) nlaVar.e, 0, (int) (-f), 0, (int) nlaVar.f, (int) nlaVar.h, 0, 0);
        nlaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nla nlaVar = this.a;
        float f3 = nlaVar.e + f;
        nlaVar.e = f3;
        float f4 = nlaVar.f;
        if (f3 < f4) {
            nlaVar.e = f4;
            f3 = f4;
        }
        float f5 = nlaVar.h;
        if (f3 > f5) {
            nlaVar.e = f5;
        }
        nlaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        nla nlaVar = this.a;
        ArrayList arrayList = nlaVar.K;
        for (int i = 0; i < arrayList.size(); i++) {
            ska skaVar = (ska) arrayList.get(i);
            if (((ska) arrayList.get(i)).a.T0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = nlaVar.O;
                int i3 = skaVar.b;
                if (i2 != i3) {
                    nlaVar.c(i3, true, false);
                } else {
                    nlaVar.R.k(false);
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
