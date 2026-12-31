package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class ft8 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final itf c;

    public ft8(itf itfVar) {
        this.c = itfVar;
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
        if (Math.abs(x) > pm.d1(true, 0.4f) && Math.abs(x) / 3.0f > y && this.a && !this.b) {
            this.a = false;
            tu tuVar = new tu(this, x, (byte) 4);
            itf itfVar = this.c;
            ValueAnimator valueAnimator = itfVar.b0;
            if (valueAnimator != null) {
                this.b = true;
                pm.i3(tuVar, (valueAnimator.getDuration() - itfVar.b0.getCurrentPlayTime()) + 50);
            } else {
                tuVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
