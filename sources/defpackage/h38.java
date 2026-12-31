package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class h38 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final j38 d;

    public h38(j38 j38Var) {
        this.d = j38Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        j38 j38Var = this.d;
        boolean contains = j38Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (j38Var.f != contains) {
            j38Var.f = contains;
            j38Var.invalidate();
            if (contains) {
                i38 i38Var = j38Var.O;
                if (i38Var != null) {
                    f = i38Var.get();
                } else {
                    f = j38Var.L.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return j38Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        j38 j38Var = this.d;
        if (j38Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / j38Var.e.height();
            float f4 = j38Var.K;
            float f5 = j38Var.J;
            float a = o3i.a(of4.A(f4, f5, y, f3), f5, f4);
            i38 i38Var = j38Var.O;
            if (i38Var != null) {
                i38Var.x1(a);
            } else {
                j38Var.L.c = a;
            }
            j38Var.x.f(true, a);
            Runnable runnable = j38Var.M;
            if (runnable != null) {
                runnable.run();
            }
            j38Var.invalidate();
        }
        return j38Var.f;
    }
}
