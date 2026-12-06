package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class mo4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final oo4 c;

    public mo4(oo4 oo4Var) {
        this.c = oo4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        oo4 oo4Var = this.c;
        if (oo4Var.f && !oo4Var.n) {
            kxa kxaVar = oo4Var.c.m;
            if ((f / 7.0f) + ((float) kxaVar.i) >= oo4Var.getWidth() / 2.0f) {
                displayMetrics = oo4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = oo4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            kxaVar.i = oo4.a(displayMetrics, f3);
            oo4Var.d.m.i = oo4.b(oo4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) oo4Var.d.m.i));
            oo4Var.c.h();
            oo4Var.d.h();
            oo4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        oo4 oo4Var = this.c;
        int i = oo4Var.G;
        if (!oo4Var.n) {
            ul.r(oo4Var.r);
        }
        if (!oo4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) oo4Var.c.m.i;
            this.b = (float) oo4Var.d.m.i;
            oo4Var.f = true;
        }
        if (oo4Var.f && !oo4Var.n) {
            oo4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            oo4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            oo4Var.c.h();
            oo4Var.d.h();
        }
        return oo4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        oo4 oo4Var = this.c;
        if (!oo4Var.n && !oo4Var.s) {
            oo4Var.c(true);
            return true;
        }
        return false;
    }
}
