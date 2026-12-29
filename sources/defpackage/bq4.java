package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class bq4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final dq4 c;

    public bq4(dq4 dq4Var) {
        this.c = dq4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        dq4 dq4Var = this.c;
        if (dq4Var.f && !dq4Var.n) {
            tza tzaVar = dq4Var.c.m;
            if ((f / 7.0f) + ((float) tzaVar.i) >= dq4Var.getWidth() / 2.0f) {
                displayMetrics = dq4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = dq4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            tzaVar.i = dq4.a(displayMetrics, f3);
            dq4Var.d.m.i = dq4.b(dq4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) dq4Var.d.m.i));
            dq4Var.c.h();
            dq4Var.d.h();
            dq4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        dq4 dq4Var = this.c;
        int i = dq4Var.J;
        if (!dq4Var.n) {
            nm.r(dq4Var.r);
        }
        if (!dq4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) dq4Var.c.m.i;
            this.b = (float) dq4Var.d.m.i;
            dq4Var.f = true;
        }
        if (dq4Var.f && !dq4Var.n) {
            dq4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            dq4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            dq4Var.c.h();
            dq4Var.d.h();
        }
        return dq4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        dq4 dq4Var = this.c;
        if (!dq4Var.n && !dq4Var.s) {
            dq4Var.c(true);
            return true;
        }
        return false;
    }
}
