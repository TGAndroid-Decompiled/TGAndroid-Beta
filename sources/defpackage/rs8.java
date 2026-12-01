package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class rs8 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final jpc c;

    public rs8(jpc jpcVar) {
        this.c = jpcVar;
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
        if (Math.abs(x) > gl.a1(true, 0.4f) && Math.abs(x) / 3.0f > y && this.a && !this.b) {
            this.a = false;
            gt gtVar = new gt(this, x, (byte) 3);
            jpc jpcVar = this.c;
            ValueAnimator valueAnimator = jpcVar.V;
            if (valueAnimator != null) {
                this.b = true;
                gl.e3(gtVar, (valueAnimator.getDuration() - jpcVar.V.getCurrentPlayTime()) + 50);
            } else {
                gtVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
