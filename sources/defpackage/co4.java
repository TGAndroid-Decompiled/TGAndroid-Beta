package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class co4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final fo4 c;

    public co4(fo4 fo4Var) {
        this.c = fo4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        fo4 fo4Var = this.c;
        if (fo4Var.f && !fo4Var.n) {
            ova ovaVar = fo4Var.c.m;
            if ((f / 7.0f) + ((float) ovaVar.i) >= fo4Var.getWidth() / 2.0f) {
                displayMetrics = fo4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = fo4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            ovaVar.i = fo4.a(displayMetrics, f3);
            fo4Var.d.m.i = fo4.b(fo4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) fo4Var.d.m.i));
            fo4Var.c.h();
            fo4Var.d.h();
            fo4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        fo4 fo4Var = this.c;
        int i = fo4Var.G;
        if (!fo4Var.n) {
            pl.r(fo4Var.r);
        }
        if (!fo4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) fo4Var.c.m.i;
            this.b = (float) fo4Var.d.m.i;
            fo4Var.f = true;
        }
        if (fo4Var.f && !fo4Var.n) {
            fo4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            fo4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            fo4Var.c.h();
            fo4Var.d.h();
        }
        return fo4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        fo4 fo4Var = this.c;
        if (!fo4Var.n && !fo4Var.s) {
            fo4Var.c(true);
            return true;
        }
        return false;
    }
}
