package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class ep4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final gp4 c;

    public ep4(gp4 gp4Var) {
        this.c = gp4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        gp4 gp4Var = this.c;
        if (gp4Var.f && !gp4Var.n) {
            kza kzaVar = gp4Var.c.m;
            if ((f / 7.0f) + ((float) kzaVar.i) >= gp4Var.getWidth() / 2.0f) {
                displayMetrics = gp4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = gp4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            kzaVar.i = gp4.a(displayMetrics, f3);
            gp4Var.d.m.i = gp4.b(gp4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) gp4Var.d.m.i));
            gp4Var.c.h();
            gp4Var.d.h();
            gp4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        gp4 gp4Var = this.c;
        int i = gp4Var.G;
        if (!gp4Var.n) {
            bm.r(gp4Var.r);
        }
        if (!gp4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) gp4Var.c.m.i;
            this.b = (float) gp4Var.d.m.i;
            gp4Var.f = true;
        }
        if (gp4Var.f && !gp4Var.n) {
            gp4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            gp4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            gp4Var.c.h();
            gp4Var.d.h();
        }
        return gp4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        gp4 gp4Var = this.c;
        if (!gp4Var.n && !gp4Var.s) {
            gp4Var.c(true);
            return true;
        }
        return false;
    }
}
