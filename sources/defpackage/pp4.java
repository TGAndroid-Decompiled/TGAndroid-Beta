package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class pp4 extends qz4 {
    public float a;
    public float b;
    public final int c;
    public final tp4 d;

    public pp4(tp4 tp4Var, int i) {
        this.d = tp4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        tp4 tp4Var = this.d;
        if (!tp4Var.d && !tp4Var.N && !tp4Var.K && tp4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        tp4 tp4Var = this.d;
        jsc jscVar = tp4Var.I;
        wo8 wo8Var = tp4Var.b;
        if (tp4Var.b() && tp4Var.c()) {
            if (motionEvent.getX() >= tp4Var.A * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = wo8Var.getDuration();
            long k = wo8Var.k();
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
                jscVar.c(true);
                jscVar.b(!z);
                long j2 = jscVar.o + 10000;
                jscVar.o = j2;
                jscVar.p = wi6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                wo8Var.d(j);
                jscVar.e(0L);
                tp4Var.L = ((float) j) / ((float) duration);
                es1 es1Var = tp4Var.q;
                if (es1Var != null) {
                    es1Var.invalidate();
                }
                lp4 lp4Var = tp4Var.o;
                if (lp4Var != null) {
                    lp4Var.invalidate();
                }
                if (!tp4Var.x) {
                    tp4Var.x = true;
                    tp4Var.q(true);
                    if (!tp4Var.z) {
                        tp4Var.z = true;
                        bm.h3(tp4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        tp4 tp4Var = this.d;
        if (tp4Var.x) {
            for (int i = 1; i < tp4Var.k.getChildCount(); i++) {
                View childAt = tp4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    tp4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = tp4Var.E;
        this.b = tp4Var.F;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        tp4 tp4Var = this.d;
        if (tp4Var.d && tp4Var.u && tp4Var.h() > 0.0f && Math.abs(f) > bm.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((tp4Var.A / 2.0f) + tp4Var.E < bm.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                tp4Var.o();
                return true;
            }
        }
        if (!tp4Var.u || tp4Var.v) {
            return false;
        }
        l1b l1bVar = tp4Var.G;
        l1bVar.a = f;
        l1bVar.b = tp4Var.E;
        l1bVar.c = true;
        l1bVar.m.i = tp4.p((f / 7.0f) + f3, tp4Var.A);
        tp4Var.G.h();
        l1b l1bVar2 = tp4Var.H;
        l1bVar2.a = f2;
        l1bVar2.b = tp4Var.F;
        l1bVar2.c = true;
        l1bVar2.m.i = tp4.e((f2 / 10.0f) + f4, tp4Var.B);
        tp4Var.H.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        tp4 tp4Var = this.d;
        WindowManager.LayoutParams layoutParams = tp4Var.f;
        if (!tp4Var.u && tp4Var.y == null && !tp4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                tp4Var.u = true;
                tp4Var.G.d();
                tp4Var.H.d();
                tp4Var.R = false;
                tp4Var.b.V();
                bm.r(tp4Var.T);
            }
        }
        if (tp4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            tp4Var.F = rawY;
            l1b l1bVar = tp4Var.G;
            if (l1bVar.f) {
                l1bVar.m.i = rawX;
            } else {
                tp4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            tp4Var.v();
            if (tp4Var.d) {
                tp4Var.j.setAlpha(1.0f - (u7f.a(tp4Var.h() / (tp4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        tp4 tp4Var = this.d;
        mp4 mp4Var = tp4Var.V;
        if (tp4Var.d) {
            tp4Var.r();
            return true;
        }
        if (tp4Var.y == null) {
            if (tp4Var.z) {
                bm.r(mp4Var);
                tp4Var.z = false;
            }
            boolean z = !tp4Var.x;
            tp4Var.x = z;
            tp4Var.q(z);
            if (tp4Var.x) {
                bm.h3(mp4Var, 2500L);
                tp4Var.z = true;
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
