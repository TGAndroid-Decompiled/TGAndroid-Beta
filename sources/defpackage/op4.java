package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class op4 extends hz4 {
    public float a;
    public float b;
    public final int c;
    public final rp4 d;

    public op4(rp4 rp4Var, int i) {
        this.d = rp4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        rp4 rp4Var = this.d;
        if (!rp4Var.d && !rp4Var.N && !rp4Var.K && rp4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        rp4 rp4Var = this.d;
        toc tocVar = rp4Var.I;
        an8 an8Var = rp4Var.b;
        if (rp4Var.b() && rp4Var.c()) {
            if (motionEvent.getX() >= rp4Var.A * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = an8Var.getDuration();
            long n = an8Var.n();
            if (z) {
                i = 10000;
            } else {
                i = -10000;
            }
            long j = i + n;
            if (j > duration) {
                j = duration;
            } else if (j < 0) {
                if (j >= -9000) {
                    j = 0;
                }
                return true;
            }
            if (n != j) {
                tocVar.c(true);
                tocVar.b(!z);
                long j2 = tocVar.o + 10000;
                tocVar.o = j2;
                tocVar.p = fi6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                an8Var.g(j);
                tocVar.e(0L);
                rp4Var.L = ((float) j) / ((float) duration);
                ls1 ls1Var = rp4Var.q;
                if (ls1Var != null) {
                    ls1Var.invalidate();
                }
                kp4 kp4Var = rp4Var.o;
                if (kp4Var != null) {
                    kp4Var.invalidate();
                }
                if (!rp4Var.x) {
                    rp4Var.x = true;
                    rp4Var.q(true);
                    if (!rp4Var.z) {
                        rp4Var.z = true;
                        bm.g3(rp4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        rp4 rp4Var = this.d;
        if (rp4Var.x) {
            for (int i = 1; i < rp4Var.k.getChildCount(); i++) {
                View childAt = rp4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    rp4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = rp4Var.E;
        this.b = rp4Var.F;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        rp4 rp4Var = this.d;
        if (rp4Var.d && rp4Var.u && rp4Var.h() > 0.0f && Math.abs(f) > bm.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((rp4Var.A / 2.0f) + rp4Var.E < bm.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                rp4Var.o();
                return true;
            }
        }
        if (!rp4Var.u || rp4Var.v) {
            return false;
        }
        jza jzaVar = rp4Var.G;
        jzaVar.a = f;
        jzaVar.b = rp4Var.E;
        jzaVar.c = true;
        jzaVar.m.i = rp4.p((f / 7.0f) + f3, rp4Var.A);
        rp4Var.G.h();
        jza jzaVar2 = rp4Var.H;
        jzaVar2.a = f2;
        jzaVar2.b = rp4Var.F;
        jzaVar2.c = true;
        jzaVar2.m.i = rp4.e((f2 / 10.0f) + f4, rp4Var.B);
        rp4Var.H.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        rp4 rp4Var = this.d;
        WindowManager.LayoutParams layoutParams = rp4Var.f;
        if (!rp4Var.u && rp4Var.y == null && !rp4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                rp4Var.u = true;
                rp4Var.G.d();
                rp4Var.H.d();
                rp4Var.R = false;
                rp4Var.b.P0();
                bm.r(rp4Var.T);
            }
        }
        if (rp4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            rp4Var.F = rawY;
            jza jzaVar = rp4Var.G;
            if (jzaVar.f) {
                jzaVar.m.i = rawX;
            } else {
                rp4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            rp4Var.v();
            if (rp4Var.d) {
                rp4Var.j.setAlpha(1.0f - (c4f.a(rp4Var.h() / (rp4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        rp4 rp4Var = this.d;
        lp4 lp4Var = rp4Var.V;
        if (rp4Var.d) {
            rp4Var.r();
            return true;
        }
        if (rp4Var.y == null) {
            if (rp4Var.z) {
                bm.r(lp4Var);
                rp4Var.z = false;
            }
            boolean z = !rp4Var.x;
            rp4Var.x = z;
            rp4Var.q(z);
            if (rp4Var.x) {
                bm.g3(lp4Var, 2500L);
                rp4Var.z = true;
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
