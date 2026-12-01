package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class n18 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final p18 d;

    public n18(p18 p18Var) {
        this.d = p18Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        p18 p18Var = this.d;
        boolean contains = p18Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (p18Var.f != contains) {
            p18Var.f = contains;
            p18Var.invalidate();
            if (contains) {
                o18 o18Var = p18Var.L;
                if (o18Var != null) {
                    f = o18Var.get();
                } else {
                    f = p18Var.I.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return p18Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        p18 p18Var = this.d;
        if (p18Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / p18Var.e.height();
            float f4 = p18Var.H;
            float f5 = p18Var.G;
            float a = bze.a(nf4.A(f4, f5, y, f3), f5, f4);
            o18 o18Var = p18Var.L;
            if (o18Var != null) {
                o18Var.F(a);
            } else {
                p18Var.I.c = a;
            }
            p18Var.x.e(true, a);
            Runnable runnable = p18Var.J;
            if (runnable != null) {
                runnable.run();
            }
            p18Var.invalidate();
        }
        return p18Var.f;
    }
}
