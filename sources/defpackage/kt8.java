package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class kt8 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final kqc c;

    public kt8(kqc kqcVar) {
        this.c = kqcVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        this.a = true;
        return super.onDown(motionEvent);
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = motionEvent.getX() - motionEvent2.getX();
        float y = motionEvent.getY() - motionEvent2.getY();
        if (Math.abs(x) > ol.a1(true, 0.4f) && Math.abs(x) / 3.0f > y && this.a && !this.b) {
            this.a = false;
            ut utVar = new ut(this, x, (byte) 3);
            kqc kqcVar = this.c;
            ValueAnimator valueAnimator = kqcVar.V;
            if (valueAnimator != null) {
                this.b = true;
                ol.e3(utVar, (valueAnimator.getDuration() - kqcVar.V.getCurrentPlayTime()) + 50);
            } else {
                utVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
