package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class qr8 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final hoc c;

    public qr8(hoc hocVar) {
        this.c = hocVar;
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
        if (Math.abs(x) > hl.a1(true, 0.4f) && Math.abs(x) / 3.0f > y && this.a && !this.b) {
            this.a = false;
            ht htVar = new ht(this, x, (byte) 3);
            hoc hocVar = this.c;
            ValueAnimator valueAnimator = hocVar.V;
            if (valueAnimator != null) {
                this.b = true;
                hl.e3(htVar, (valueAnimator.getDuration() - hocVar.V.getCurrentPlayTime()) + 50);
            } else {
                htVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
