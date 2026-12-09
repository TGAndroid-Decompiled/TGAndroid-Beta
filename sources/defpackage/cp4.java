package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class cp4 extends vy4 {
    public float a;
    public float b;
    public final int c;
    public final gp4 d;

    public cp4(gp4 gp4Var, int i) {
        this.d = gp4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        gp4 gp4Var = this.d;
        if (!gp4Var.d && !gp4Var.N && !gp4Var.K && gp4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        gp4 gp4Var = this.d;
        knc kncVar = gp4Var.I;
        km8 km8Var = gp4Var.b;
        if (gp4Var.b() && gp4Var.c()) {
            if (motionEvent.getX() >= gp4Var.A * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = km8Var.getDuration();
            long k = km8Var.k();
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
                kncVar.c(true);
                kncVar.b(!z);
                long j2 = kncVar.o + 10000;
                kncVar.o = j2;
                kncVar.p = kh6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                km8Var.f(j);
                kncVar.e(0L);
                gp4Var.L = ((float) j) / ((float) duration);
                ep4 ep4Var = gp4Var.q;
                if (ep4Var != null) {
                    ep4Var.invalidate();
                }
                yo4 yo4Var = gp4Var.o;
                if (yo4Var != null) {
                    yo4Var.invalidate();
                }
                if (!gp4Var.x) {
                    gp4Var.x = true;
                    gp4Var.q(true);
                    if (!gp4Var.z) {
                        gp4Var.z = true;
                        bm.g3(gp4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        gp4 gp4Var = this.d;
        if (gp4Var.x) {
            for (int i = 1; i < gp4Var.k.getChildCount(); i++) {
                View childAt = gp4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    gp4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = gp4Var.E;
        this.b = gp4Var.F;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        gp4 gp4Var = this.d;
        if (gp4Var.d && gp4Var.u && gp4Var.h() > 0.0f && Math.abs(f) > bm.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((gp4Var.A / 2.0f) + gp4Var.E < bm.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                gp4Var.o();
                return true;
            }
        }
        if (!gp4Var.u || gp4Var.v) {
            return false;
        }
        fya fyaVar = gp4Var.G;
        fyaVar.a = f;
        fyaVar.b = gp4Var.E;
        fyaVar.c = true;
        fyaVar.m.i = gp4.p((f / 7.0f) + f3, gp4Var.A);
        gp4Var.G.h();
        fya fyaVar2 = gp4Var.H;
        fyaVar2.a = f2;
        fyaVar2.b = gp4Var.F;
        fyaVar2.c = true;
        fyaVar2.m.i = gp4.e((f2 / 10.0f) + f4, gp4Var.B);
        gp4Var.H.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        gp4 gp4Var = this.d;
        WindowManager.LayoutParams layoutParams = gp4Var.f;
        if (!gp4Var.u && gp4Var.y == null && !gp4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                gp4Var.u = true;
                gp4Var.G.d();
                gp4Var.H.d();
                gp4Var.R = false;
                gp4Var.b.Y();
                bm.r(gp4Var.T);
            }
        }
        if (gp4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            gp4Var.F = rawY;
            fya fyaVar = gp4Var.G;
            if (fyaVar.f) {
                fyaVar.m.i = rawX;
            } else {
                gp4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            gp4Var.v();
            if (gp4Var.d) {
                gp4Var.j.setAlpha(1.0f - (r2f.a(gp4Var.h() / (gp4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        gp4 gp4Var = this.d;
        zo4 zo4Var = gp4Var.V;
        if (gp4Var.d) {
            gp4Var.r();
            return true;
        }
        if (gp4Var.y == null) {
            if (gp4Var.z) {
                bm.r(zo4Var);
                gp4Var.z = false;
            }
            boolean z = !gp4Var.x;
            gp4Var.x = z;
            gp4Var.q(z);
            if (gp4Var.x) {
                bm.g3(zo4Var, 2500L);
                gp4Var.z = true;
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
