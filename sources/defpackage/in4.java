package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class in4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final kn4 c;

    public in4(kn4 kn4Var) {
        this.c = kn4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        kn4 kn4Var = this.c;
        if (kn4Var.f && !kn4Var.n) {
            uua uuaVar = kn4Var.c.m;
            if ((f / 7.0f) + ((float) uuaVar.i) >= kn4Var.getWidth() / 2.0f) {
                displayMetrics = kn4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = kn4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            uuaVar.i = kn4.a(displayMetrics, f3);
            kn4Var.d.m.i = kn4.b(kn4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) kn4Var.d.m.i));
            kn4Var.c.h();
            kn4Var.d.h();
            kn4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        kn4 kn4Var = this.c;
        int i = kn4Var.G;
        if (!kn4Var.n) {
            gl.r(kn4Var.r);
        }
        if (!kn4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) kn4Var.c.m.i;
            this.b = (float) kn4Var.d.m.i;
            kn4Var.f = true;
        }
        if (kn4Var.f && !kn4Var.n) {
            kn4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            kn4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            kn4Var.c.h();
            kn4Var.d.h();
        }
        return kn4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        kn4 kn4Var = this.c;
        if (!kn4Var.n && !kn4Var.s) {
            kn4Var.c(true);
            return true;
        }
        return false;
    }
}
