package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class ro4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final uo4 c;

    public ro4(uo4 uo4Var) {
        this.c = uo4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        uo4 uo4Var = this.c;
        if (uo4Var.f && !uo4Var.n) {
            gya gyaVar = uo4Var.c.m;
            if ((f / 7.0f) + ((float) gyaVar.i) >= uo4Var.getWidth() / 2.0f) {
                displayMetrics = uo4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = uo4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            gyaVar.i = uo4.a(displayMetrics, f3);
            uo4Var.d.m.i = uo4.b(uo4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) uo4Var.d.m.i));
            uo4Var.c.h();
            uo4Var.d.h();
            uo4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        uo4 uo4Var = this.c;
        int i = uo4Var.G;
        if (!uo4Var.n) {
            bm.r(uo4Var.r);
        }
        if (!uo4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) uo4Var.c.m.i;
            this.b = (float) uo4Var.d.m.i;
            uo4Var.f = true;
        }
        if (uo4Var.f && !uo4Var.n) {
            uo4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            uo4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            uo4Var.c.h();
            uo4Var.d.h();
        }
        return uo4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        uo4 uo4Var = this.c;
        if (!uo4Var.n && !uo4Var.s) {
            uo4Var.c(true);
            return true;
        }
        return false;
    }
}
