package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class mo4 extends cy4 {
    public float a;
    public float b;
    public final int c;
    public final qo4 d;

    public mo4(qo4 qo4Var, int i) {
        this.d = qo4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        qo4 qo4Var = this.d;
        if (!qo4Var.d && !qo4Var.N && !qo4Var.K && qo4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        qo4 qo4Var = this.d;
        tkc tkcVar = qo4Var.I;
        oj8 oj8Var = qo4Var.b;
        if (qo4Var.b() && qo4Var.c()) {
            if (motionEvent.getX() >= qo4Var.A * 0.5f) {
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
                tkcVar.p = pf6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                oj8Var.d(j);
                tkcVar.e(0L);
                qo4Var.L = ((float) j) / ((float) duration);
                oo4 oo4Var = qo4Var.q;
                if (oo4Var != null) {
                    oo4Var.invalidate();
                }
                io4 io4Var = qo4Var.o;
                if (io4Var != null) {
                    io4Var.invalidate();
                }
                if (!qo4Var.x) {
                    qo4Var.x = true;
                    qo4Var.q(true);
                    if (!qo4Var.z) {
                        qo4Var.z = true;
                        ol.e3(qo4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        qo4 qo4Var = this.d;
        if (qo4Var.x) {
            for (int i = 1; i < qo4Var.k.getChildCount(); i++) {
                View childAt = qo4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    qo4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = qo4Var.E;
        this.b = qo4Var.F;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        qo4 qo4Var = this.d;
        if (qo4Var.d && qo4Var.u && qo4Var.h() > 0.0f && Math.abs(f) > ol.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((qo4Var.A / 2.0f) + qo4Var.E < ol.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                qo4Var.o();
                return true;
            }
        }
        if (!qo4Var.u || qo4Var.v) {
            return false;
        }
        nva nvaVar = qo4Var.G;
        nvaVar.a = f;
        nvaVar.b = qo4Var.E;
        nvaVar.c = true;
        nvaVar.m.i = qo4.p((f / 7.0f) + f3, qo4Var.A);
        qo4Var.G.h();
        nva nvaVar2 = qo4Var.H;
        nvaVar2.a = f2;
        nvaVar2.b = qo4Var.F;
        nvaVar2.c = true;
        nvaVar2.m.i = qo4.e((f2 / 10.0f) + f4, qo4Var.B);
        qo4Var.H.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        qo4 qo4Var = this.d;
        WindowManager.LayoutParams layoutParams = qo4Var.f;
        if (!qo4Var.u && qo4Var.y == null && !qo4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                qo4Var.u = true;
                qo4Var.G.d();
                qo4Var.H.d();
                qo4Var.R = false;
                qo4Var.b.R();
                ol.r(qo4Var.T);
            }
        }
        if (qo4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            qo4Var.F = rawY;
            nva nvaVar = qo4Var.G;
            if (nvaVar.f) {
                nvaVar.m.i = rawX;
            } else {
                qo4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            qo4Var.v();
            if (qo4Var.d) {
                qo4Var.j.setAlpha(1.0f - (zze.a(qo4Var.h() / (qo4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        qo4 qo4Var = this.d;
        jo4 jo4Var = qo4Var.V;
        if (qo4Var.d) {
            qo4Var.r();
            return true;
        }
        if (qo4Var.y == null) {
            if (qo4Var.z) {
                ol.r(jo4Var);
                qo4Var.z = false;
            }
            boolean z = !qo4Var.x;
            qo4Var.x = z;
            qo4Var.q(z);
            if (qo4Var.x) {
                ol.e3(jo4Var, 2500L);
                qo4Var.z = true;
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
