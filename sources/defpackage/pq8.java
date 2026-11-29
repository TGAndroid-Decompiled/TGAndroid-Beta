package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class pq8 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final jnc c;

    public pq8(jnc jncVar) {
        this.c = jncVar;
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
        if (Math.abs(x) > hm.Z0(true, 0.4f) && Math.abs(x) / 3.0f > y && this.a && !this.b) {
            this.a = false;
            iu iuVar = new iu(this, x, (byte) 3);
            jnc jncVar = this.c;
            ValueAnimator valueAnimator = jncVar.V;
            if (valueAnimator != null) {
                this.b = true;
                hm.d3(iuVar, (valueAnimator.getDuration() - jncVar.V.getCurrentPlayTime()) + 50);
            } else {
                iuVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
