package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class ow8 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final hhf c;

    public ow8(hhf hhfVar) {
        this.c = hhfVar;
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
        if (Math.abs(x) > nm.d1(true, 0.4f) && Math.abs(x) / 3.0f > y && this.a && !this.b) {
            this.a = false;
            su suVar = new su(this, x, (byte) 4);
            hhf hhfVar = this.c;
            ValueAnimator valueAnimator = hhfVar.b0;
            if (valueAnimator != null) {
                this.b = true;
                nm.i3(suVar, (valueAnimator.getDuration() - hhfVar.b0.getCurrentPlayTime()) + 50);
            } else {
                suVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
