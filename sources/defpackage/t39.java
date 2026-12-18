package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class t39 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final c5d c;

    public t39(c5d c5dVar) {
        this.c = c5dVar;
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
        if (Math.abs(x) > cm.c1(true, 0.4f) && Math.abs(x) / 3.0f > y && this.a && !this.b) {
            this.a = false;
            iu iuVar = new iu(this, x, (byte) 4);
            c5d c5dVar = this.c;
            ValueAnimator valueAnimator = c5dVar.b0;
            if (valueAnimator != null) {
                this.b = true;
                cm.g3(iuVar, (valueAnimator.getDuration() - c5dVar.b0.getCurrentPlayTime()) + 50);
            } else {
                iuVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
