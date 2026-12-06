package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class r38 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final t38 d;

    public r38(t38 t38Var) {
        this.d = t38Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        t38 t38Var = this.d;
        boolean contains = t38Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (t38Var.f != contains) {
            t38Var.f = contains;
            t38Var.invalidate();
            if (contains) {
                s38 s38Var = t38Var.L;
                if (s38Var != null) {
                    f = s38Var.get();
                } else {
                    f = t38Var.I.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return t38Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        t38 t38Var = this.d;
        if (t38Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / t38Var.e.height();
            float f4 = t38Var.H;
            float f5 = t38Var.G;
            float a = t1f.a(xg4.A(f4, f5, y, f3), f5, f4);
            s38 s38Var = t38Var.L;
            if (s38Var != null) {
                s38Var.O(a);
            } else {
                t38Var.I.c = a;
            }
            t38Var.x.e(true, a);
            Runnable runnable = t38Var.J;
            if (runnable != null) {
                runnable.run();
            }
            t38Var.invalidate();
        }
        return t38Var.f;
    }
}
