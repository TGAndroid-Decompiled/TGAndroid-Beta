package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class ew8 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final ysc c;

    public ew8(ysc yscVar) {
        this.c = yscVar;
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
        if (Math.abs(x) > bm.c1(true, 0.4f) && Math.abs(x) / 3.0f > y && this.a && !this.b) {
            this.a = false;
            fu fuVar = new fu(this, x, (byte) 3);
            ysc yscVar = this.c;
            ValueAnimator valueAnimator = yscVar.V;
            if (valueAnimator != null) {
                this.b = true;
                bm.g3(fuVar, (valueAnimator.getDuration() - yscVar.V.getCurrentPlayTime()) + 50);
            } else {
                fuVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
