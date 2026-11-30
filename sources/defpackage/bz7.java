package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class bz7 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final dz7 d;

    public bz7(dz7 dz7Var) {
        this.d = dz7Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        dz7 dz7Var = this.d;
        boolean contains = dz7Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (dz7Var.f != contains) {
            dz7Var.f = contains;
            dz7Var.invalidate();
            if (contains) {
                cz7 cz7Var = dz7Var.L;
                if (cz7Var != null) {
                    f = cz7Var.get();
                } else {
                    f = dz7Var.I.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return dz7Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        dz7 dz7Var = this.d;
        if (dz7Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / dz7Var.e.height();
            float f4 = dz7Var.H;
            float f5 = dz7Var.G;
            float a = bwe.a(me4.A(f4, f5, y, f3), f5, f4);
            cz7 cz7Var = dz7Var.L;
            if (cz7Var != null) {
                cz7Var.G(a);
            } else {
                dz7Var.I.c = a;
            }
            dz7Var.x.e(true, a);
            Runnable runnable = dz7Var.J;
            if (runnable != null) {
                runnable.run();
            }
            dz7Var.invalidate();
        }
        return dz7Var.f;
    }
}
