package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class jt4 extends n35 {
    public float a;
    public float b;
    public final int c;
    public final nt4 d;

    public jt4(nt4 nt4Var, int i) {
        this.d = nt4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        nt4 nt4Var = this.d;
        if (!nt4Var.d && !nt4Var.O && !nt4Var.L && nt4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        nt4 nt4Var = this.d;
        iyc iycVar = nt4Var.J;
        wt8 wt8Var = nt4Var.b;
        if (nt4Var.b() && nt4Var.c()) {
            if (motionEvent.getX() >= nt4Var.B * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = wt8Var.getDuration();
            long k = wt8Var.k();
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
                iycVar.c(true);
                iycVar.b(!z);
                long j2 = iycVar.o + 10000;
                iycVar.o = j2;
                iycVar.p = on6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                wt8Var.c(j);
                iycVar.e(0L);
                nt4Var.M = ((float) j) / ((float) duration);
                dt1 dt1Var = nt4Var.r;
                if (dt1Var != null) {
                    dt1Var.invalidate();
                }
                ft4 ft4Var = nt4Var.p;
                if (ft4Var != null) {
                    ft4Var.invalidate();
                }
                if (!nt4Var.y) {
                    nt4Var.y = true;
                    nt4Var.q(true);
                    if (!nt4Var.A) {
                        nt4Var.A = true;
                        cm.g3(nt4Var.W, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        nt4 nt4Var = this.d;
        if (nt4Var.y) {
            for (int i = 1; i < nt4Var.l.getChildCount(); i++) {
                View childAt = nt4Var.l.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    nt4Var.x = childAt;
                    return true;
                }
            }
        }
        this.a = nt4Var.F;
        this.b = nt4Var.G;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        nt4 nt4Var = this.d;
        if (nt4Var.d && nt4Var.v && nt4Var.h() > 0.0f && Math.abs(f) > cm.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((nt4Var.B / 2.0f) + nt4Var.F < cm.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                nt4Var.o();
                return true;
            }
        }
        if (!nt4Var.v || nt4Var.w) {
            return false;
        }
        j7b j7bVar = nt4Var.H;
        j7bVar.a = f;
        j7bVar.b = nt4Var.F;
        j7bVar.c = true;
        j7bVar.m.i = nt4.p((f / 7.0f) + f3, nt4Var.B);
        nt4Var.H.h();
        j7b j7bVar2 = nt4Var.I;
        j7bVar2.a = f2;
        j7bVar2.b = nt4Var.G;
        j7bVar2.c = true;
        j7bVar2.m.i = nt4.e((f2 / 10.0f) + f4, nt4Var.C);
        nt4Var.I.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nt4 nt4Var = this.d;
        WindowManager.LayoutParams layoutParams = nt4Var.g;
        if (!nt4Var.v && nt4Var.z == null && !nt4Var.w) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                nt4Var.v = true;
                nt4Var.H.d();
                nt4Var.I.d();
                nt4Var.S = false;
                nt4Var.b.T();
                cm.r(nt4Var.U);
            }
        }
        if (nt4Var.v && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            nt4Var.G = rawY;
            j7b j7bVar = nt4Var.H;
            if (j7bVar.f) {
                j7bVar.m.i = rawX;
            } else {
                nt4Var.F = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            nt4Var.v();
            if (nt4Var.d) {
                nt4Var.k.setAlpha(1.0f - (dff.a(nt4Var.h() / (nt4Var.B / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        nt4 nt4Var = this.d;
        gt4 gt4Var = nt4Var.W;
        if (nt4Var.d) {
            nt4Var.r();
            return true;
        }
        if (nt4Var.z == null) {
            if (nt4Var.A) {
                cm.r(gt4Var);
                nt4Var.A = false;
            }
            boolean z = !nt4Var.y;
            nt4Var.y = z;
            nt4Var.q(z);
            if (nt4Var.y) {
                cm.g3(gt4Var, 2500L);
                nt4Var.A = true;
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
