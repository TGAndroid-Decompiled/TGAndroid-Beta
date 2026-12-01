package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class m18 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final o18 d;

    public m18(o18 o18Var) {
        this.d = o18Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        o18 o18Var = this.d;
        boolean contains = o18Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (o18Var.f != contains) {
            o18Var.f = contains;
            o18Var.invalidate();
            if (contains) {
                n18 n18Var = o18Var.L;
                if (n18Var != null) {
                    f = n18Var.get();
                } else {
                    f = o18Var.I.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return o18Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        o18 o18Var = this.d;
        if (o18Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / o18Var.e.height();
            float f4 = o18Var.H;
            float f5 = o18Var.G;
            float a = aze.a(of4.A(f4, f5, y, f3), f5, f4);
            n18 n18Var = o18Var.L;
            if (n18Var != null) {
                n18Var.F(a);
            } else {
                o18Var.I.c = a;
            }
            o18Var.x.e(true, a);
            Runnable runnable = o18Var.J;
            if (runnable != null) {
                runnable.run();
            }
            o18Var.invalidate();
        }
        return o18Var.f;
    }
}
