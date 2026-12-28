package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class aq4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final cq4 c;

    public aq4(cq4 cq4Var) {
        this.c = cq4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        cq4 cq4Var = this.c;
        if (cq4Var.f && !cq4Var.n) {
            yxa yxaVar = cq4Var.c.m;
            if ((f / 7.0f) + ((float) yxaVar.i) >= cq4Var.getWidth() / 2.0f) {
                displayMetrics = cq4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = cq4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            yxaVar.i = cq4.a(displayMetrics, f3);
            cq4Var.d.m.i = cq4.b(cq4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) cq4Var.d.m.i));
            cq4Var.c.h();
            cq4Var.d.h();
            cq4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        cq4 cq4Var = this.c;
        int i = cq4Var.J;
        if (!cq4Var.n) {
            nm.r(cq4Var.r);
        }
        if (!cq4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) cq4Var.c.m.i;
            this.b = (float) cq4Var.d.m.i;
            cq4Var.f = true;
        }
        if (cq4Var.f && !cq4Var.n) {
            cq4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            cq4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            cq4Var.c.h();
            cq4Var.d.h();
        }
        return cq4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        cq4 cq4Var = this.c;
        if (!cq4Var.n && !cq4Var.s) {
            cq4Var.c(true);
            return true;
        }
        return false;
    }
}
