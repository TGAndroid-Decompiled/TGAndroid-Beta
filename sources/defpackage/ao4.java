package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class ao4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final do4 c;

    public ao4(do4 do4Var) {
        this.c = do4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        do4 do4Var = this.c;
        if (do4Var.f && !do4Var.n) {
            nva nvaVar = do4Var.c.m;
            if ((f / 7.0f) + ((float) nvaVar.i) >= do4Var.getWidth() / 2.0f) {
                displayMetrics = do4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = do4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            nvaVar.i = do4.a(displayMetrics, f3);
            do4Var.d.m.i = do4.b(do4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) do4Var.d.m.i));
            do4Var.c.h();
            do4Var.d.h();
            do4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        do4 do4Var = this.c;
        int i = do4Var.G;
        if (!do4Var.n) {
            ol.r(do4Var.r);
        }
        if (!do4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) do4Var.c.m.i;
            this.b = (float) do4Var.d.m.i;
            do4Var.f = true;
        }
        if (do4Var.f && !do4Var.n) {
            do4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            do4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            do4Var.c.h();
            do4Var.d.h();
        }
        return do4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        do4 do4Var = this.c;
        if (!do4Var.n && !do4Var.s) {
            do4Var.c(true);
            return true;
        }
        return false;
    }
}
