package defpackage;

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class gp4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final ip4 c;

    public gp4(ip4 ip4Var) {
        this.c = ip4Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        ip4 ip4Var = this.c;
        if (ip4Var.f && !ip4Var.n) {
            nza nzaVar = ip4Var.c.m;
            if ((f / 7.0f) + ((float) nzaVar.i) >= ip4Var.getWidth() / 2.0f) {
                displayMetrics = ip4Var.getResources().getDisplayMetrics();
                f3 = 2.1474836E9f;
            } else {
                displayMetrics = ip4Var.getResources().getDisplayMetrics();
                f3 = -2.1474836E9f;
            }
            nzaVar.i = ip4.a(displayMetrics, f3);
            ip4Var.d.m.i = ip4.b(ip4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) ip4Var.d.m.i));
            ip4Var.c.h();
            ip4Var.d.h();
            ip4Var.h = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ip4 ip4Var = this.c;
        int i = ip4Var.G;
        if (!ip4Var.n) {
            bm.r(ip4Var.r);
        }
        if (!ip4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) ip4Var.c.m.i;
            this.b = (float) ip4Var.d.m.i;
            ip4Var.f = true;
        }
        if (ip4Var.f && !ip4Var.n) {
            ip4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            ip4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            ip4Var.c.h();
            ip4Var.d.h();
        }
        return ip4Var.f;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ip4 ip4Var = this.c;
        if (!ip4Var.n && !ip4Var.s) {
            ip4Var.c(true);
            return true;
        }
        return false;
    }
}
