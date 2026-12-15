package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class p58 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final r58 d;

    public p58(r58 r58Var) {
        this.d = r58Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        r58 r58Var = this.d;
        boolean contains = r58Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (r58Var.f != contains) {
            r58Var.f = contains;
            r58Var.invalidate();
            if (contains) {
                q58 q58Var = r58Var.L;
                if (q58Var != null) {
                    f = q58Var.get();
                } else {
                    f = r58Var.I.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return r58Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        r58 r58Var = this.d;
        if (r58Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / r58Var.e.height();
            float f4 = r58Var.H;
            float f5 = r58Var.G;
            float a = c4f.a(go4.z(f4, f5, y, f3), f5, f4);
            q58 q58Var = r58Var.L;
            if (q58Var != null) {
                q58Var.K1(a);
            } else {
                r58Var.I.c = a;
            }
            r58Var.x.e(true, a);
            Runnable runnable = r58Var.J;
            if (runnable != null) {
                runnable.run();
            }
            r58Var.invalidate();
        }
        return r58Var.f;
    }
}
