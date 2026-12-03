package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class jt8 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final jqc c;

    public jt8(jqc jqcVar) {
        this.c = jqcVar;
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
            jqc jqcVar = this.c;
            ValueAnimator valueAnimator = jqcVar.V;
            if (valueAnimator != null) {
                this.b = true;
                ol.e3(utVar, (valueAnimator.getDuration() - jqcVar.V.getCurrentPlayTime()) + 50);
            } else {
                utVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
