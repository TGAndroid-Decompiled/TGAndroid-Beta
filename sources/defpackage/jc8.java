package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class jc8 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final lc8 d;

    public jc8(lc8 lc8Var) {
        this.d = lc8Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        lc8 lc8Var = this.d;
        boolean contains = lc8Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (lc8Var.f != contains) {
            lc8Var.f = contains;
            lc8Var.invalidate();
            if (contains) {
                kc8 kc8Var = lc8Var.O;
                if (kc8Var != null) {
                    f = kc8Var.get();
                } else {
                    f = lc8Var.L.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return lc8Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        lc8 lc8Var = this.d;
        if (lc8Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / lc8Var.e.height();
            float f4 = lc8Var.K;
            float f5 = lc8Var.J;
            float a = dff.a(nk4.z(f4, f5, y, f3), f5, f4);
            kc8 kc8Var = lc8Var.O;
            if (kc8Var != null) {
                kc8Var.d1(a);
            } else {
                lc8Var.L.c = a;
            }
            lc8Var.x.e(true, a);
            Runnable runnable = lc8Var.M;
            if (runnable != null) {
                runnable.run();
            }
            lc8Var.invalidate();
        }
        return lc8Var.f;
    }
}
