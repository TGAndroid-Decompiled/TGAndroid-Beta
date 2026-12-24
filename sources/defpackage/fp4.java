package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class fp4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final hp4 c;

    public fp4(hp4 hp4Var) {
        this.c = hp4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        hp4 hp4Var = this.c;
        if (hp4Var.f && !hp4Var.n) {
            m1b m1bVar = hp4Var.c.m;
            if ((f / 7.0f) + ((float) m1bVar.i) >= hp4Var.getWidth() / 2.0f) {
                displayMetrics = hp4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = hp4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            m1bVar.i = hp4.a(displayMetrics, f3);
            hp4Var.d.m.i = hp4.b(hp4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) hp4Var.d.m.i));
            hp4Var.c.h();
            hp4Var.d.h();
            hp4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        hp4 hp4Var = this.c;
        int i = hp4Var.G;
        if (!hp4Var.n) {
            bm.r(hp4Var.r);
        }
        if (!hp4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) hp4Var.c.m.i;
            this.b = (float) hp4Var.d.m.i;
            hp4Var.f = true;
        }
        if (hp4Var.f && !hp4Var.n) {
            hp4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            hp4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            hp4Var.c.h();
            hp4Var.d.h();
        }
        return hp4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        hp4 hp4Var = this.c;
        if (!hp4Var.n && !hp4Var.s) {
            hp4Var.c(true);
            return true;
        }
        return false;
    }
}
