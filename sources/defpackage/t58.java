package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class t58 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final v58 d;

    public t58(v58 v58Var) {
        this.d = v58Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        v58 v58Var = this.d;
        boolean contains = v58Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (v58Var.f != contains) {
            v58Var.f = contains;
            v58Var.invalidate();
            if (contains) {
                u58 u58Var = v58Var.L;
                if (u58Var != null) {
                    f = u58Var.get();
                } else {
                    f = v58Var.I.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return v58Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        v58 v58Var = this.d;
        if (v58Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / v58Var.e.height();
            float f4 = v58Var.H;
            float f5 = v58Var.G;
            float a = o4f.a(jo4.z(f4, f5, y, f3), f5, f4);
            u58 u58Var = v58Var.L;
            if (u58Var != null) {
                u58Var.K1(a);
            } else {
                v58Var.I.c = a;
            }
            v58Var.x.e(true, a);
            Runnable runnable = v58Var.J;
            if (runnable != null) {
                runnable.run();
            }
            v58Var.invalidate();
        }
        return v58Var.f;
    }
}
