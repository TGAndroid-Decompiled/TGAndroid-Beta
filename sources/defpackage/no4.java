package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class no4 extends dy4 {
    public float a;
    public float b;
    public final int c;
    public final ro4 d;

    public no4(ro4 ro4Var, int i) {
        this.d = ro4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        ro4 ro4Var = this.d;
        if (!ro4Var.d && !ro4Var.N && !ro4Var.K && ro4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        ro4 ro4Var = this.d;
        tkc tkcVar = ro4Var.I;
        oj8 oj8Var = ro4Var.b;
        if (ro4Var.b() && ro4Var.c()) {
            if (motionEvent.getX() >= ro4Var.A * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = oj8Var.getDuration();
            long k = oj8Var.k();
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
                tkcVar.c(true);
                tkcVar.b(!z);
                long j2 = tkcVar.o + 10000;
                tkcVar.o = j2;
                tkcVar.p = qf6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                oj8Var.d(j);
                tkcVar.e(0L);
                ro4Var.L = ((float) j) / ((float) duration);
                po4 po4Var = ro4Var.q;
                if (po4Var != null) {
                    po4Var.invalidate();
                }
                jo4 jo4Var = ro4Var.o;
                if (jo4Var != null) {
                    jo4Var.invalidate();
                }
                if (!ro4Var.x) {
                    ro4Var.x = true;
                    ro4Var.q(true);
                    if (!ro4Var.z) {
                        ro4Var.z = true;
                        pl.f3(ro4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        ro4 ro4Var = this.d;
        if (ro4Var.x) {
            for (int i = 1; i < ro4Var.k.getChildCount(); i++) {
                View childAt = ro4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    ro4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = ro4Var.E;
        this.b = ro4Var.F;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        ro4 ro4Var = this.d;
        if (ro4Var.d && ro4Var.u && ro4Var.h() > 0.0f && Math.abs(f) > pl.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((ro4Var.A / 2.0f) + ro4Var.E < pl.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                ro4Var.o();
                return true;
            }
        }
        if (!ro4Var.u || ro4Var.v) {
            return false;
        }
        nva nvaVar = ro4Var.G;
        nvaVar.a = f;
        nvaVar.b = ro4Var.E;
        nvaVar.c = true;
        nvaVar.m.i = ro4.p((f / 7.0f) + f3, ro4Var.A);
        ro4Var.G.h();
        nva nvaVar2 = ro4Var.H;
        nvaVar2.a = f2;
        nvaVar2.b = ro4Var.F;
        nvaVar2.c = true;
        nvaVar2.m.i = ro4.e((f2 / 10.0f) + f4, ro4Var.B);
        ro4Var.H.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ro4 ro4Var = this.d;
        WindowManager.LayoutParams layoutParams = ro4Var.f;
        if (!ro4Var.u && ro4Var.y == null && !ro4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                ro4Var.u = true;
                ro4Var.G.d();
                ro4Var.H.d();
                ro4Var.R = false;
                ro4Var.b.R();
                pl.r(ro4Var.T);
            }
        }
        if (ro4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            ro4Var.F = rawY;
            nva nvaVar = ro4Var.G;
            if (nvaVar.f) {
                nvaVar.m.i = rawX;
            } else {
                ro4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            ro4Var.v();
            if (ro4Var.d) {
                ro4Var.j.setAlpha(1.0f - (yze.a(ro4Var.h() / (ro4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        ro4 ro4Var = this.d;
        ko4 ko4Var = ro4Var.V;
        if (ro4Var.d) {
            ro4Var.r();
            return true;
        }
        if (ro4Var.y == null) {
            if (ro4Var.z) {
                pl.r(ko4Var);
                ro4Var.z = false;
            }
            boolean z = !ro4Var.x;
            ro4Var.x = z;
            ro4Var.q(z);
            if (ro4Var.x) {
                pl.f3(ko4Var, 2500L);
                ro4Var.z = true;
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
