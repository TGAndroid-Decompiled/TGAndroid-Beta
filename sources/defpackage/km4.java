package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class km4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final mm4 c;

    public km4(mm4 mm4Var) {
        this.c = mm4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        mm4 mm4Var = this.c;
        if (mm4Var.f && !mm4Var.n) {
            qta qtaVar = mm4Var.c.m;
            if ((f / 7.0f) + ((float) qtaVar.i) >= mm4Var.getWidth() / 2.0f) {
                displayMetrics = mm4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = mm4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            qtaVar.i = mm4.a(displayMetrics, f3);
            mm4Var.d.m.i = mm4.b(mm4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) mm4Var.d.m.i));
            mm4Var.c.h();
            mm4Var.d.h();
            mm4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        mm4 mm4Var = this.c;
        int i = mm4Var.G;
        if (!mm4Var.n) {
            hl.r(mm4Var.r);
        }
        if (!mm4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) mm4Var.c.m.i;
            this.b = (float) mm4Var.d.m.i;
            mm4Var.f = true;
        }
        if (mm4Var.f && !mm4Var.n) {
            mm4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            mm4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            mm4Var.c.h();
            mm4Var.d.h();
        }
        return mm4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        mm4 mm4Var = this.c;
        if (!mm4Var.n && !mm4Var.s) {
            mm4Var.c(true);
            return true;
        }
        return false;
    }
}
