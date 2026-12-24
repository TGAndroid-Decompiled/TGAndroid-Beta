package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class pu4 extends r45 {
    public float a;
    public float b;
    public final int c;
    public final su4 d;

    public pu4(su4 su4Var, int i) {
        this.d = su4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        su4 su4Var = this.d;
        if (!su4Var.d && !su4Var.O && !su4Var.L && su4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        su4 su4Var = this.d;
        t0d t0dVar = su4Var.J;
        iv8 iv8Var = su4Var.b;
        if (su4Var.b() && su4Var.c()) {
            if (motionEvent.getX() >= su4Var.B * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = iv8Var.getDuration();
            long k = iv8Var.k();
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
                t0dVar.c(true);
                t0dVar.b(!z);
                long j2 = t0dVar.o + 10000;
                t0dVar.o = j2;
                t0dVar.p = xo6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                iv8Var.c(j);
                t0dVar.e(0L);
                su4Var.M = ((float) j) / ((float) duration);
                dd ddVar = su4Var.r;
                if (ddVar != null) {
                    ddVar.invalidate();
                }
                lu4 lu4Var = su4Var.p;
                if (lu4Var != null) {
                    lu4Var.invalidate();
                }
                if (!su4Var.y) {
                    su4Var.y = true;
                    su4Var.q(true);
                    if (!su4Var.A) {
                        su4Var.A = true;
                        cn.h3(su4Var.W, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        su4 su4Var = this.d;
        if (su4Var.y) {
            for (int i = 1; i < su4Var.l.getChildCount(); i++) {
                View childAt = su4Var.l.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    su4Var.x = childAt;
                    return true;
                }
            }
        }
        this.a = su4Var.F;
        this.b = su4Var.G;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        su4 su4Var = this.d;
        if (su4Var.d && su4Var.v && su4Var.h() > 0.0f && Math.abs(f) > cn.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((su4Var.B / 2.0f) + su4Var.F < cn.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                su4Var.o();
                return true;
            }
        }
        if (!su4Var.v || su4Var.w) {
            return false;
        }
        g9b g9bVar = su4Var.H;
        g9bVar.a = f;
        g9bVar.b = su4Var.F;
        g9bVar.c = true;
        g9bVar.m.i = su4.p((f / 7.0f) + f3, su4Var.B);
        su4Var.H.h();
        g9b g9bVar2 = su4Var.I;
        g9bVar2.a = f2;
        g9bVar2.b = su4Var.G;
        g9bVar2.c = true;
        g9bVar2.m.i = su4.e((f2 / 10.0f) + f4, su4Var.C);
        su4Var.I.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        su4 su4Var = this.d;
        WindowManager.LayoutParams layoutParams = su4Var.g;
        if (!su4Var.v && su4Var.z == null && !su4Var.w) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                su4Var.v = true;
                su4Var.H.d();
                su4Var.I.d();
                su4Var.S = false;
                su4Var.b.W();
                cn.r(su4Var.U);
            }
        }
        if (su4Var.v && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            su4Var.G = rawY;
            g9b g9bVar = su4Var.H;
            if (g9bVar.f) {
                g9bVar.m.i = rawX;
            } else {
                su4Var.F = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            su4Var.v();
            if (su4Var.d) {
                su4Var.k.setAlpha(1.0f - (qhf.a(su4Var.h() / (su4Var.B / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        su4 su4Var = this.d;
        mu4 mu4Var = su4Var.W;
        if (su4Var.d) {
            su4Var.r();
            return true;
        }
        if (su4Var.z == null) {
            if (su4Var.A) {
                cn.r(mu4Var);
                su4Var.A = false;
            }
            boolean z = !su4Var.y;
            su4Var.y = z;
            su4Var.q(z);
            if (su4Var.y) {
                cn.h3(mu4Var, 2500L);
                su4Var.A = true;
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
