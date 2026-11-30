package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class fm4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final hm4 c;

    public fm4(hm4 hm4Var) {
        this.c = hm4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        hm4 hm4Var = this.c;
        if (hm4Var.f && !hm4Var.n) {
            isa isaVar = hm4Var.c.m;
            if ((f / 7.0f) + ((float) isaVar.i) >= hm4Var.getWidth() / 2.0f) {
                displayMetrics = hm4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = hm4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            isaVar.i = hm4.a(displayMetrics, f3);
            hm4Var.d.m.i = hm4.b(hm4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) hm4Var.d.m.i));
            hm4Var.c.h();
            hm4Var.d.h();
            hm4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        hm4 hm4Var = this.c;
        int i = hm4Var.G;
        if (!hm4Var.n) {
            gl.r(hm4Var.r);
        }
        if (!hm4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) hm4Var.c.m.i;
            this.b = (float) hm4Var.d.m.i;
            hm4Var.f = true;
        }
        if (hm4Var.f && !hm4Var.n) {
            hm4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            hm4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            hm4Var.c.h();
            hm4Var.d.h();
        }
        return hm4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        hm4 hm4Var = this.c;
        if (!hm4Var.n && !hm4Var.s) {
            hm4Var.c(true);
            return true;
        }
        return false;
    }
}
