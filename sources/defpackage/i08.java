package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class i08 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final k08 d;

    public i08(k08 k08Var) {
        this.d = k08Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        k08 k08Var = this.d;
        boolean contains = k08Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (k08Var.f != contains) {
            k08Var.f = contains;
            k08Var.invalidate();
            if (contains) {
                j08 j08Var = k08Var.L;
                if (j08Var != null) {
                    f = j08Var.get();
                } else {
                    f = k08Var.I.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return k08Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        k08 k08Var = this.d;
        if (k08Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / k08Var.e.height();
            float f4 = k08Var.H;
            float f5 = k08Var.G;
            float a = xxe.a(se4.A(f4, f5, y, f3), f5, f4);
            j08 j08Var = k08Var.L;
            if (j08Var != null) {
                j08Var.E(a);
            } else {
                k08Var.I.c = a;
            }
            k08Var.x.e(true, a);
            Runnable runnable = k08Var.J;
            if (runnable != null) {
                runnable.run();
            }
            k08Var.invalidate();
        }
        return k08Var.f;
    }
}
