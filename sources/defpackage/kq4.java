package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class kq4 extends l05 {
    public float a;
    public float b;
    public final int c;
    public final oq4 d;

    public kq4(oq4 oq4Var, int i) {
        this.d = oq4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        oq4 oq4Var = this.d;
        if (!oq4Var.d && !oq4Var.O && !oq4Var.L && oq4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        oq4 oq4Var = this.d;
        jaf jafVar = oq4Var.J;
        um8 um8Var = oq4Var.b;
        if (oq4Var.b() && oq4Var.c()) {
            if (motionEvent.getX() >= oq4Var.B * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = um8Var.getDuration();
            long k = um8Var.k();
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
                jafVar.c(true);
                jafVar.b(!z);
                long j2 = jafVar.o + 10000;
                jafVar.o = j2;
                jafVar.p = ki6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                um8Var.d(j);
                jafVar.e(0L);
                oq4Var.M = ((float) j) / ((float) duration);
                zc zcVar = oq4Var.r;
                if (zcVar != null) {
                    zcVar.invalidate();
                }
                gq4 gq4Var = oq4Var.p;
                if (gq4Var != null) {
                    gq4Var.invalidate();
                }
                if (!oq4Var.y) {
                    oq4Var.y = true;
                    oq4Var.q(true);
                    if (!oq4Var.A) {
                        oq4Var.A = true;
                        nm.i3(oq4Var.W, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        oq4 oq4Var = this.d;
        if (oq4Var.y) {
            for (int i = 1; i < oq4Var.l.getChildCount(); i++) {
                View childAt = oq4Var.l.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    oq4Var.x = childAt;
                    return true;
                }
            }
        }
        this.a = oq4Var.F;
        this.b = oq4Var.G;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        oq4 oq4Var = this.d;
        if (oq4Var.d && oq4Var.v && oq4Var.h() > 0.0f && Math.abs(f) > nm.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((oq4Var.B / 2.0f) + oq4Var.F < nm.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                oq4Var.o();
                return true;
            }
        }
        if (!oq4Var.v || oq4Var.w) {
            return false;
        }
        xxa xxaVar = oq4Var.H;
        xxaVar.a = f;
        xxaVar.b = oq4Var.F;
        xxaVar.c = true;
        xxaVar.m.i = oq4.p((f / 7.0f) + f3, oq4Var.B);
        oq4Var.H.h();
        xxa xxaVar2 = oq4Var.I;
        xxaVar2.a = f2;
        xxaVar2.b = oq4Var.G;
        xxaVar2.c = true;
        xxaVar2.m.i = oq4.e((f2 / 10.0f) + f4, oq4Var.C);
        oq4Var.I.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        oq4 oq4Var = this.d;
        WindowManager.LayoutParams layoutParams = oq4Var.g;
        if (!oq4Var.v && oq4Var.z == null && !oq4Var.w) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                oq4Var.v = true;
                oq4Var.H.d();
                oq4Var.I.d();
                oq4Var.S = false;
                oq4Var.b.K();
                nm.r(oq4Var.U);
            }
        }
        if (oq4Var.v && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            oq4Var.G = rawY;
            xxa xxaVar = oq4Var.H;
            if (xxaVar.f) {
                xxaVar.m.i = rawX;
            } else {
                oq4Var.F = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            oq4Var.v();
            if (oq4Var.d) {
                oq4Var.k.setAlpha(1.0f - (trh.a(oq4Var.h() / (oq4Var.B / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        oq4 oq4Var = this.d;
        hq4 hq4Var = oq4Var.W;
        if (oq4Var.d) {
            oq4Var.r();
            return true;
        }
        if (oq4Var.z == null) {
            if (oq4Var.A) {
                nm.r(hq4Var);
                oq4Var.A = false;
            }
            boolean z = !oq4Var.y;
            oq4Var.y = z;
            oq4Var.q(z);
            if (oq4Var.y) {
                nm.i3(hq4Var, 2500L);
                oq4Var.A = true;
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
