package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class v58 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final x58 d;

    public v58(x58 x58Var) {
        this.d = x58Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        x58 x58Var = this.d;
        boolean contains = x58Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (x58Var.f != contains) {
            x58Var.f = contains;
            x58Var.invalidate();
            if (contains) {
                w58 w58Var = x58Var.L;
                if (w58Var != null) {
                    f = w58Var.get();
                } else {
                    f = x58Var.I.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return x58Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        x58 x58Var = this.d;
        if (x58Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / x58Var.e.height();
            float f4 = x58Var.H;
            float f5 = x58Var.G;
            float a = q4f.a(jo4.z(f4, f5, y, f3), f5, f4);
            w58 w58Var = x58Var.L;
            if (w58Var != null) {
                w58Var.K1(a);
            } else {
                x58Var.I.c = a;
            }
            x58Var.x.e(true, a);
            Runnable runnable = x58Var.J;
            if (runnable != null) {
                runnable.run();
            }
            x58Var.invalidate();
        }
        return x58Var.f;
    }
}
