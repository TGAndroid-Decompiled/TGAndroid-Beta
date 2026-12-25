package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class h49 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final b6d c;

    public h49(b6d b6dVar) {
        this.c = b6dVar;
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
            b6d b6dVar = this.c;
            ValueAnimator valueAnimator = b6dVar.b0;
            if (valueAnimator != null) {
                this.b = true;
                cn.h3(ivVar, (valueAnimator.getDuration() - b6dVar.b0.getCurrentPlayTime()) + 50);
            } else {
                ivVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
