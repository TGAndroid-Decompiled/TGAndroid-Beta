package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class hp4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final jp4 c;

    public hp4(jp4 jp4Var) {
        this.c = jp4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        jp4 jp4Var = this.c;
        if (jp4Var.f && !jp4Var.n) {
            qza qzaVar = jp4Var.c.m;
            if ((f / 7.0f) + ((float) qzaVar.i) >= jp4Var.getWidth() / 2.0f) {
                displayMetrics = jp4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = jp4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            qzaVar.i = jp4.a(displayMetrics, f3);
            jp4Var.d.m.i = jp4.b(jp4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) jp4Var.d.m.i));
            jp4Var.c.h();
            jp4Var.d.h();
            jp4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        jp4 jp4Var = this.c;
        int i = jp4Var.G;
        if (!jp4Var.n) {
            bm.r(jp4Var.r);
        }
        if (!jp4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) jp4Var.c.m.i;
            this.b = (float) jp4Var.d.m.i;
            jp4Var.f = true;
        }
        if (jp4Var.f && !jp4Var.n) {
            jp4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            jp4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            jp4Var.c.h();
            jp4Var.d.h();
        }
        return jp4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        jp4 jp4Var = this.c;
        if (!jp4Var.n && !jp4Var.s) {
            jp4Var.c(true);
            return true;
        }
        return false;
    }
}
