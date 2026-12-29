package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class lq4 extends m05 {
    public float a;
    public float b;
    public final int c;
    public final pq4 d;

    public lq4(pq4 pq4Var, int i) {
        this.d = pq4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        pq4 pq4Var = this.d;
        if (!pq4Var.d && !pq4Var.O && !pq4Var.L && pq4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        pq4 pq4Var = this.d;
        fef fefVar = pq4Var.J;
        mo8 mo8Var = pq4Var.b;
        if (pq4Var.b() && pq4Var.c()) {
            if (motionEvent.getX() >= pq4Var.B * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = mo8Var.getDuration();
            long k = mo8Var.k();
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
                fefVar.c(true);
                fefVar.b(!z);
                long j2 = fefVar.o + 10000;
                fefVar.o = j2;
                fefVar.p = fj6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                mo8Var.d(j);
                fefVar.e(0L);
                pq4Var.M = ((float) j) / ((float) duration);
                zc zcVar = pq4Var.r;
                if (zcVar != null) {
                    zcVar.invalidate();
                }
                hq4 hq4Var = pq4Var.p;
                if (hq4Var != null) {
                    hq4Var.invalidate();
                }
                if (!pq4Var.y) {
                    pq4Var.y = true;
                    pq4Var.q(true);
                    if (!pq4Var.A) {
                        pq4Var.A = true;
                        nm.i3(pq4Var.W, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        pq4 pq4Var = this.d;
        if (pq4Var.y) {
            for (int i = 1; i < pq4Var.l.getChildCount(); i++) {
                View childAt = pq4Var.l.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    pq4Var.x = childAt;
                    return true;
                }
            }
        }
        this.a = pq4Var.F;
        this.b = pq4Var.G;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        pq4 pq4Var = this.d;
        if (pq4Var.d && pq4Var.v && pq4Var.h() > 0.0f && Math.abs(f) > nm.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((pq4Var.B / 2.0f) + pq4Var.F < nm.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                pq4Var.o();
                return true;
            }
        }
        if (!pq4Var.v || pq4Var.w) {
            return false;
        }
        sza szaVar = pq4Var.H;
        szaVar.a = f;
        szaVar.b = pq4Var.F;
        szaVar.c = true;
        szaVar.m.i = pq4.p((f / 7.0f) + f3, pq4Var.B);
        pq4Var.H.h();
        sza szaVar2 = pq4Var.I;
        szaVar2.a = f2;
        szaVar2.b = pq4Var.G;
        szaVar2.c = true;
        szaVar2.m.i = pq4.e((f2 / 10.0f) + f4, pq4Var.C);
        pq4Var.I.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        pq4 pq4Var = this.d;
        WindowManager.LayoutParams layoutParams = pq4Var.g;
        if (!pq4Var.v && pq4Var.z == null && !pq4Var.w) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                pq4Var.v = true;
                pq4Var.H.d();
                pq4Var.I.d();
                pq4Var.S = false;
                pq4Var.b.K();
                nm.r(pq4Var.U);
            }
        }
        if (pq4Var.v && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            pq4Var.G = rawY;
            sza szaVar = pq4Var.H;
            if (szaVar.f) {
                szaVar.m.i = rawX;
            } else {
                pq4Var.F = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            pq4Var.v();
            if (pq4Var.d) {
                pq4Var.k.setAlpha(1.0f - (mvh.a(pq4Var.h() / (pq4Var.B / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        pq4 pq4Var = this.d;
        iq4 iq4Var = pq4Var.W;
        if (pq4Var.d) {
            pq4Var.r();
            return true;
        }
        if (pq4Var.z == null) {
            if (pq4Var.A) {
                nm.r(iq4Var);
                pq4Var.A = false;
            }
            boolean z = !pq4Var.y;
            pq4Var.y = z;
            pq4Var.q(z);
            if (pq4Var.y) {
                nm.i3(iq4Var, 2500L);
                pq4Var.A = true;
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
