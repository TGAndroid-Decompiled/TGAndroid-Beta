package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class j18 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final l18 d;

    public j18(l18 l18Var) {
        this.d = l18Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        l18 l18Var = this.d;
        boolean contains = l18Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (l18Var.f != contains) {
            l18Var.f = contains;
            l18Var.invalidate();
            if (contains) {
                k18 k18Var = l18Var.L;
                if (k18Var != null) {
                    f = k18Var.get();
                } else {
                    f = l18Var.I.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return l18Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        l18 l18Var = this.d;
        if (l18Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / l18Var.e.height();
            float f4 = l18Var.H;
            float f5 = l18Var.G;
            float a = xye.a(nf4.A(f4, f5, y, f3), f5, f4);
            k18 k18Var = l18Var.L;
            if (k18Var != null) {
                k18Var.F(a);
            } else {
                l18Var.I.c = a;
            }
            l18Var.x.e(true, a);
            Runnable runnable = l18Var.J;
            if (runnable != null) {
                runnable.run();
            }
            l18Var.invalidate();
        }
        return l18Var.f;
    }
}
