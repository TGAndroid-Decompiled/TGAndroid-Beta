package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class s58 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final u58 d;

    public s58(u58 u58Var) {
        this.d = u58Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        u58 u58Var = this.d;
        boolean contains = u58Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (u58Var.f != contains) {
            u58Var.f = contains;
            u58Var.invalidate();
            if (contains) {
                t58 t58Var = u58Var.L;
                if (t58Var != null) {
                    f = t58Var.get();
                } else {
                    f = u58Var.I.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return u58Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        u58 u58Var = this.d;
        if (u58Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / u58Var.e.height();
            float f4 = u58Var.H;
            float f5 = u58Var.G;
            float a = m4f.a(io4.z(f4, f5, y, f3), f5, f4);
            t58 t58Var = u58Var.L;
            if (t58Var != null) {
                t58Var.K1(a);
            } else {
                u58Var.I.c = a;
            }
            u58Var.x.e(true, a);
            Runnable runnable = u58Var.J;
            if (runnable != null) {
                runnable.run();
            }
            u58Var.invalidate();
        }
        return u58Var.f;
    }
}
