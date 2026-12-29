package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class r78 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final t78 d;

    public r78(t78 t78Var) {
        this.d = t78Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        t78 t78Var = this.d;
        boolean contains = t78Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (t78Var.f != contains) {
            t78Var.f = contains;
            t78Var.invalidate();
            if (contains) {
                s78 s78Var = t78Var.O;
                if (s78Var != null) {
                    f = s78Var.get();
                } else {
                    f = t78Var.L.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return t78Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        t78 t78Var = this.d;
        if (t78Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / t78Var.e.height();
            float f4 = t78Var.K;
            float f5 = t78Var.J;
            float a = mvh.a(sh4.z(f4, f5, y, f3), f5, f4);
            s78 s78Var = t78Var.O;
            if (s78Var != null) {
                s78Var.I0(a);
            } else {
                t78Var.L.c = a;
            }
            t78Var.x.f(true, a);
            Runnable runnable = t78Var.M;
            if (runnable != null) {
                runnable.run();
            }
            t78Var.invalidate();
        }
        return t78Var.f;
    }
}
