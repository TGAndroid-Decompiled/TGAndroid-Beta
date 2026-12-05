package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class tu8 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final yrc c;

    public tu8(yrc yrcVar) {
        this.c = yrcVar;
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
        if (Math.abs(x) > pl.b1(true, 0.4f) && Math.abs(x) / 3.0f > y && this.a && !this.b) {
            this.a = false;
            vt vtVar = new vt(this, x, (byte) 3);
            yrc yrcVar = this.c;
            ValueAnimator valueAnimator = yrcVar.V;
            if (valueAnimator != null) {
                this.b = true;
                pl.f3(vtVar, (valueAnimator.getDuration() - yrcVar.V.getCurrentPlayTime()) + 50);
            } else {
                vtVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
