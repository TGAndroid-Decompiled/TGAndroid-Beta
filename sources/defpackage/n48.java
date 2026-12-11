package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class n48 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final p48 d;

    public n48(p48 p48Var) {
        this.d = p48Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        p48 p48Var = this.d;
        boolean contains = p48Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (p48Var.f != contains) {
            p48Var.f = contains;
            p48Var.invalidate();
            if (contains) {
                o48 o48Var = p48Var.L;
                if (o48Var != null) {
                    f = o48Var.get();
                } else {
                    f = p48Var.I.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return p48Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        p48 p48Var = this.d;
        if (p48Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / p48Var.e.height();
            float f4 = p48Var.H;
            float f5 = p48Var.G;
            float a = i2f.a(ah4.A(f4, f5, y, f3), f5, f4);
            o48 o48Var = p48Var.L;
            if (o48Var != null) {
                o48Var.O(a);
            } else {
                p48Var.I.c = a;
            }
            p48Var.x.e(true, a);
            Runnable runnable = p48Var.J;
            if (runnable != null) {
                runnable.run();
            }
            p48Var.invalidate();
        }
        return p48Var.f;
    }
}
