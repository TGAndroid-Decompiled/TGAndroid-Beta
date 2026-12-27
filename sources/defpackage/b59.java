package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class b59 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final sqe c;

    public b59(sqe sqeVar) {
        this.c = sqeVar;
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
        if (Math.abs(x) > an.d1(true, 0.4f) && Math.abs(x) / 3.0f > y && this.a && !this.b) {
            this.a = false;
            gv gvVar = new gv(this, x, (byte) 4);
            sqe sqeVar = this.c;
            ValueAnimator valueAnimator = sqeVar.b0;
            if (valueAnimator != null) {
                this.b = true;
                an.i3(gvVar, (valueAnimator.getDuration() - sqeVar.b0.getCurrentPlayTime()) + 50);
            } else {
                gvVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
