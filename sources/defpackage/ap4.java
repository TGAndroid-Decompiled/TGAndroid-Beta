package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class ap4 extends ty4 {
    public float a;
    public float b;
    public final int c;
    public final ep4 d;

    public ap4(ep4 ep4Var, int i) {
        this.d = ep4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        ep4 ep4Var = this.d;
        if (!ep4Var.d && !ep4Var.N && !ep4Var.K && ep4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        ep4 ep4Var = this.d;
        zmc zmcVar = ep4Var.I;
        am8 am8Var = ep4Var.b;
        if (ep4Var.b() && ep4Var.c()) {
            if (motionEvent.getX() >= ep4Var.A * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = am8Var.getDuration();
            long k = am8Var.k();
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
                zmcVar.c(true);
                zmcVar.b(!z);
                long j2 = zmcVar.o + 10000;
                zmcVar.o = j2;
                zmcVar.p = jh6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                am8Var.e(j);
                zmcVar.e(0L);
                ep4Var.L = ((float) j) / ((float) duration);
                cp4 cp4Var = ep4Var.q;
                if (cp4Var != null) {
                    cp4Var.invalidate();
                }
                wo4 wo4Var = ep4Var.o;
                if (wo4Var != null) {
                    wo4Var.invalidate();
                }
                if (!ep4Var.x) {
                    ep4Var.x = true;
                    ep4Var.q(true);
                    if (!ep4Var.z) {
                        ep4Var.z = true;
                        am.g3(ep4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        ep4 ep4Var = this.d;
        if (ep4Var.x) {
            for (int i = 1; i < ep4Var.k.getChildCount(); i++) {
                View childAt = ep4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    ep4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = ep4Var.E;
        this.b = ep4Var.F;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        ep4 ep4Var = this.d;
        if (ep4Var.d && ep4Var.u && ep4Var.h() > 0.0f && Math.abs(f) > am.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((ep4Var.A / 2.0f) + ep4Var.E < am.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                ep4Var.o();
                return true;
            }
        }
        if (!ep4Var.u || ep4Var.v) {
            return false;
        }
        zxa zxaVar = ep4Var.G;
        zxaVar.a = f;
        zxaVar.b = ep4Var.E;
        zxaVar.c = true;
        zxaVar.m.i = ep4.p((f / 7.0f) + f3, ep4Var.A);
        ep4Var.G.h();
        zxa zxaVar2 = ep4Var.H;
        zxaVar2.a = f2;
        zxaVar2.b = ep4Var.F;
        zxaVar2.c = true;
        zxaVar2.m.i = ep4.e((f2 / 10.0f) + f4, ep4Var.B);
        ep4Var.H.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ep4 ep4Var = this.d;
        WindowManager.LayoutParams layoutParams = ep4Var.f;
        if (!ep4Var.u && ep4Var.y == null && !ep4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                ep4Var.u = true;
                ep4Var.G.d();
                ep4Var.H.d();
                ep4Var.R = false;
                ep4Var.b.W();
                am.r(ep4Var.T);
            }
        }
        if (ep4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            ep4Var.F = rawY;
            zxa zxaVar = ep4Var.G;
            if (zxaVar.f) {
                zxaVar.m.i = rawX;
            } else {
                ep4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            ep4Var.v();
            if (ep4Var.d) {
                ep4Var.j.setAlpha(1.0f - (i2f.a(ep4Var.h() / (ep4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        ep4 ep4Var = this.d;
        xo4 xo4Var = ep4Var.V;
        if (ep4Var.d) {
            ep4Var.r();
            return true;
        }
        if (ep4Var.y == null) {
            if (ep4Var.z) {
                am.r(xo4Var);
                ep4Var.z = false;
            }
            boolean z = !ep4Var.x;
            ep4Var.x = z;
            ep4Var.q(z);
            if (ep4Var.x) {
                am.g3(xo4Var, 2500L);
                ep4Var.z = true;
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
