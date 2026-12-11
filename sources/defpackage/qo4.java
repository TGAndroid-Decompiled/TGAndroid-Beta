package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class qo4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final so4 c;

    public qo4(so4 so4Var) {
        this.c = so4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        so4 so4Var = this.c;
        if (so4Var.f && !so4Var.n) {
            aya ayaVar = so4Var.c.m;
            if ((f / 7.0f) + ((float) ayaVar.i) >= so4Var.getWidth() / 2.0f) {
                displayMetrics = so4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = so4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            ayaVar.i = so4.a(displayMetrics, f3);
            so4Var.d.m.i = so4.b(so4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) so4Var.d.m.i));
            so4Var.c.h();
            so4Var.d.h();
            so4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        so4 so4Var = this.c;
        int i = so4Var.G;
        if (!so4Var.n) {
            am.r(so4Var.r);
        }
        if (!so4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) so4Var.c.m.i;
            this.b = (float) so4Var.d.m.i;
            so4Var.f = true;
        }
        if (so4Var.f && !so4Var.n) {
            so4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            so4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            so4Var.c.h();
            so4Var.d.h();
        }
        return so4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        so4 so4Var = this.c;
        if (!so4Var.n && !so4Var.s) {
            so4Var.c(true);
            return true;
        }
        return false;
    }
}
