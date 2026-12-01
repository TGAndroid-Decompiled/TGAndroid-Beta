package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class sn4 extends ix4 {
    public float a;
    public float b;
    public final int c;
    public final xn4 d;

    public sn4(xn4 xn4Var, int i) {
        this.d = xn4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        xn4 xn4Var = this.d;
        if (!xn4Var.d && !xn4Var.N && !xn4Var.K && xn4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        xn4 xn4Var = this.d;
        vjc vjcVar = xn4Var.I;
        xi8 xi8Var = xn4Var.b;
        if (xn4Var.b() && xn4Var.c()) {
            if (motionEvent.getX() >= xn4Var.A * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = xi8Var.getDuration();
            long k = xi8Var.k();
            if (z) {
                i = 10000;
            } else {
                i = -10000;
            }
            long j = i + k;
            if (j > duration) {
                j = duration;
            } else if (j < 0) {
                if (j >= -9000) {
                    j = 0;
                }
                return true;
            }
            if (k != j) {
                vjcVar.c(true);
                vjcVar.b(!z);
                long j2 = vjcVar.o + 10000;
                vjcVar.o = j2;
                vjcVar.p = ve6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                xi8Var.d(j);
                vjcVar.e(0L);
                xn4Var.L = ((float) j) / ((float) duration);
                vn4 vn4Var = xn4Var.q;
                if (vn4Var != null) {
                    vn4Var.invalidate();
                }
                on4 on4Var = xn4Var.o;
                if (on4Var != null) {
                    on4Var.invalidate();
                }
                if (!xn4Var.x) {
                    xn4Var.x = true;
                    xn4Var.q(true);
                    if (!xn4Var.z) {
                        xn4Var.z = true;
                        gl.e3(xn4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        xn4 xn4Var = this.d;
        if (xn4Var.x) {
            for (int i = 1; i < xn4Var.k.getChildCount(); i++) {
                View childAt = xn4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    xn4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = xn4Var.E;
        this.b = xn4Var.F;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        xn4 xn4Var = this.d;
        if (xn4Var.d && xn4Var.u && xn4Var.h() > 0.0f && Math.abs(f) > gl.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((xn4Var.A / 2.0f) + xn4Var.E < gl.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                xn4Var.o();
                return true;
            }
        }
        if (!xn4Var.u || xn4Var.v) {
            return false;
        }
        tua tuaVar = xn4Var.G;
        tuaVar.a = f;
        tuaVar.b = xn4Var.E;
        tuaVar.c = true;
        tuaVar.m.i = xn4.p((f / 7.0f) + f3, xn4Var.A);
        xn4Var.G.h();
        tua tuaVar2 = xn4Var.H;
        tuaVar2.a = f2;
        tuaVar2.b = xn4Var.F;
        tuaVar2.c = true;
        tuaVar2.m.i = xn4.e((f2 / 10.0f) + f4, xn4Var.B);
        xn4Var.H.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        xn4 xn4Var = this.d;
        WindowManager.LayoutParams layoutParams = xn4Var.f;
        if (!xn4Var.u && xn4Var.y == null && !xn4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                xn4Var.u = true;
                xn4Var.G.d();
                xn4Var.H.d();
                xn4Var.R = false;
                xn4Var.b.Q();
                gl.r(xn4Var.T);
            }
        }
        if (xn4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            xn4Var.F = rawY;
            tua tuaVar = xn4Var.G;
            if (tuaVar.f) {
                tuaVar.m.i = rawX;
            } else {
                xn4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            xn4Var.v();
            if (xn4Var.d) {
                xn4Var.j.setAlpha(1.0f - (aze.a(xn4Var.h() / (xn4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        xn4 xn4Var = this.d;
        pn4 pn4Var = xn4Var.V;
        if (xn4Var.d) {
            xn4Var.r();
            return true;
        }
        if (xn4Var.y == null) {
            if (xn4Var.z) {
                gl.r(pn4Var);
                xn4Var.z = false;
            }
            boolean z = !xn4Var.x;
            xn4Var.x = z;
            xn4Var.q(z);
            if (xn4Var.x) {
                gl.e3(pn4Var, 2500L);
                xn4Var.z = true;
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        if (!a()) {
            onSingleTapConfirmed(motionEvent);
            return true;
        }
        return super.onSingleTapUp(motionEvent);
    }
}
