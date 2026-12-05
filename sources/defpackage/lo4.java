package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class lo4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final no4 c;

    public lo4(no4 no4Var) {
        this.c = no4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        no4 no4Var = this.c;
        if (no4Var.f && !no4Var.n) {
            bxa bxaVar = no4Var.c.m;
            if ((f / 7.0f) + ((float) bxaVar.i) >= no4Var.getWidth() / 2.0f) {
                displayMetrics = no4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = no4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            bxaVar.i = no4.a(displayMetrics, f3);
            no4Var.d.m.i = no4.b(no4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) no4Var.d.m.i));
            no4Var.c.h();
            no4Var.d.h();
            no4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        no4 no4Var = this.c;
        int i = no4Var.G;
        if (!no4Var.n) {
            pl.r(no4Var.r);
        }
        if (!no4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) no4Var.c.m.i;
            this.b = (float) no4Var.d.m.i;
            no4Var.f = true;
        }
        if (no4Var.f && !no4Var.n) {
            no4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            no4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            no4Var.c.h();
            no4Var.d.h();
        }
        return no4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        no4 no4Var = this.c;
        if (!no4Var.n && !no4Var.s) {
            no4Var.c(true);
            return true;
        }
        return false;
    }
}
