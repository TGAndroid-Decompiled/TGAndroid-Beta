package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class g59 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final l7d c;

    public g59(l7d l7dVar) {
        this.c = l7dVar;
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
        if (Math.abs(x) > cn.d1(true, 0.4f) && Math.abs(x) / 3.0f > y && this.a && !this.b) {
            this.a = false;
            iv ivVar = new iv(this, x, (byte) 4);
            l7d l7dVar = this.c;
            ValueAnimator valueAnimator = l7dVar.b0;
            if (valueAnimator != null) {
                this.b = true;
                cn.h3(ivVar, (valueAnimator.getDuration() - l7dVar.b0.getCurrentPlayTime()) + 50);
            } else {
                ivVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
