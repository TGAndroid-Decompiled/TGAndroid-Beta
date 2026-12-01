package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class hn4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final jn4 c;

    public hn4(jn4 jn4Var) {
        this.c = jn4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        jn4 jn4Var = this.c;
        if (jn4Var.f && !jn4Var.n) {
            rua ruaVar = jn4Var.c.m;
            if ((f / 7.0f) + ((float) ruaVar.i) >= jn4Var.getWidth() / 2.0f) {
                displayMetrics = jn4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = jn4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            ruaVar.i = jn4.a(displayMetrics, f3);
            jn4Var.d.m.i = jn4.b(jn4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) jn4Var.d.m.i));
            jn4Var.c.h();
            jn4Var.d.h();
            jn4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        jn4 jn4Var = this.c;
        int i = jn4Var.G;
        if (!jn4Var.n) {
            gl.r(jn4Var.r);
        }
        if (!jn4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) jn4Var.c.m.i;
            this.b = (float) jn4Var.d.m.i;
            jn4Var.f = true;
        }
        if (jn4Var.f && !jn4Var.n) {
            jn4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            jn4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            jn4Var.c.h();
            jn4Var.d.h();
        }
        return jn4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        jn4 jn4Var = this.c;
        if (!jn4Var.n && !jn4Var.s) {
            jn4Var.c(true);
            return true;
        }
        return false;
    }
}
