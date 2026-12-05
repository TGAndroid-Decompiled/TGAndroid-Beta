package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class vo4 extends ly4 {
    public float a;
    public float b;
    public final int c;
    public final zo4 d;

    public vo4(zo4 zo4Var, int i) {
        this.d = zo4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        zo4 zo4Var = this.d;
        if (!zo4Var.d && !zo4Var.N && !zo4Var.K && zo4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        zo4 zo4Var = this.d;
        hmc hmcVar = zo4Var.I;
        wk8 wk8Var = zo4Var.b;
        if (zo4Var.b() && zo4Var.c()) {
            if (motionEvent.getX() >= zo4Var.A * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = wk8Var.getDuration();
            long k = wk8Var.k();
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
                hmcVar.c(true);
                hmcVar.b(!z);
                long j2 = hmcVar.o + 10000;
                hmcVar.o = j2;
                hmcVar.p = ag6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                wk8Var.d(j);
                hmcVar.e(0L);
                zo4Var.L = ((float) j) / ((float) duration);
                xo4 xo4Var = zo4Var.q;
                if (xo4Var != null) {
                    xo4Var.invalidate();
                }
                ro4 ro4Var = zo4Var.o;
                if (ro4Var != null) {
                    ro4Var.invalidate();
                }
                if (!zo4Var.x) {
                    zo4Var.x = true;
                    zo4Var.q(true);
                    if (!zo4Var.z) {
                        zo4Var.z = true;
                        pl.f3(zo4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        zo4 zo4Var = this.d;
        if (zo4Var.x) {
            for (int i = 1; i < zo4Var.k.getChildCount(); i++) {
                View childAt = zo4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    zo4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = zo4Var.E;
        this.b = zo4Var.F;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        zo4 zo4Var = this.d;
        if (zo4Var.d && zo4Var.u && zo4Var.h() > 0.0f && Math.abs(f) > pl.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((zo4Var.A / 2.0f) + zo4Var.E < pl.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                zo4Var.o();
                return true;
            }
        }
        if (!zo4Var.u || zo4Var.v) {
            return false;
        }
        axa axaVar = zo4Var.G;
        axaVar.a = f;
        axaVar.b = zo4Var.E;
        axaVar.c = true;
        axaVar.m.i = zo4.p((f / 7.0f) + f3, zo4Var.A);
        zo4Var.G.h();
        axa axaVar2 = zo4Var.H;
        axaVar2.a = f2;
        axaVar2.b = zo4Var.F;
        axaVar2.c = true;
        axaVar2.m.i = zo4.e((f2 / 10.0f) + f4, zo4Var.B);
        zo4Var.H.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        zo4 zo4Var = this.d;
        WindowManager.LayoutParams layoutParams = zo4Var.f;
        if (!zo4Var.u && zo4Var.y == null && !zo4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                zo4Var.u = true;
                zo4Var.G.d();
                zo4Var.H.d();
                zo4Var.R = false;
                zo4Var.b.P();
                pl.r(zo4Var.T);
            }
        }
        if (zo4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            zo4Var.F = rawY;
            axa axaVar = zo4Var.G;
            if (axaVar.f) {
                axaVar.m.i = rawX;
            } else {
                zo4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            zo4Var.v();
            if (zo4Var.d) {
                zo4Var.j.setAlpha(1.0f - (p1f.a(zo4Var.h() / (zo4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        zo4 zo4Var = this.d;
        so4 so4Var = zo4Var.V;
        if (zo4Var.d) {
            zo4Var.r();
            return true;
        }
        if (zo4Var.y == null) {
            if (zo4Var.z) {
                pl.r(so4Var);
                zo4Var.z = false;
            }
            boolean z = !zo4Var.x;
            zo4Var.x = z;
            zo4Var.q(z);
            if (zo4Var.x) {
                pl.f3(so4Var, 2500L);
                zo4Var.z = true;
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
