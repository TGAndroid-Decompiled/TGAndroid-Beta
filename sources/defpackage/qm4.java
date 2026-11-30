package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class qm4 extends qv4 {
    public float a;
    public float b;
    public final int c;
    public final um4 d;

    public qm4(um4 um4Var, int i) {
        this.d = um4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        um4 um4Var = this.d;
        if (!um4Var.d && !um4Var.N && !um4Var.K && um4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        um4 um4Var = this.d;
        ihc ihcVar = um4Var.I;
        lg8 lg8Var = um4Var.b;
        if (um4Var.b() && um4Var.c()) {
            if (motionEvent.getX() >= um4Var.A * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = lg8Var.getDuration();
            long k = lg8Var.k();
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
                ihcVar.c(true);
                ihcVar.b(!z);
                long j2 = ihcVar.o + 10000;
                ihcVar.o = j2;
                ihcVar.p = sc6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                lg8Var.g(j);
                ihcVar.e(0L);
                um4Var.L = ((float) j) / ((float) duration);
                sm4 sm4Var = um4Var.q;
                if (sm4Var != null) {
                    sm4Var.invalidate();
                }
                mm4 mm4Var = um4Var.o;
                if (mm4Var != null) {
                    mm4Var.invalidate();
                }
                if (!um4Var.x) {
                    um4Var.x = true;
                    um4Var.q(true);
                    if (!um4Var.z) {
                        um4Var.z = true;
                        gl.e3(um4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        um4 um4Var = this.d;
        if (um4Var.x) {
            for (int i = 1; i < um4Var.k.getChildCount(); i++) {
                View childAt = um4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    um4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = um4Var.E;
        this.b = um4Var.F;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        um4 um4Var = this.d;
        if (um4Var.d && um4Var.u && um4Var.h() > 0.0f && Math.abs(f) > gl.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((um4Var.A / 2.0f) + um4Var.E < gl.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                um4Var.o();
                return true;
            }
        }
        if (!um4Var.u || um4Var.v) {
            return false;
        }
        hsa hsaVar = um4Var.G;
        hsaVar.a = f;
        hsaVar.b = um4Var.E;
        hsaVar.c = true;
        hsaVar.m.i = um4.p((f / 7.0f) + f3, um4Var.A);
        um4Var.G.h();
        hsa hsaVar2 = um4Var.H;
        hsaVar2.a = f2;
        hsaVar2.b = um4Var.F;
        hsaVar2.c = true;
        hsaVar2.m.i = um4.e((f2 / 10.0f) + f4, um4Var.B);
        um4Var.H.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        um4 um4Var = this.d;
        WindowManager.LayoutParams layoutParams = um4Var.f;
        if (!um4Var.u && um4Var.y == null && !um4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                um4Var.u = true;
                um4Var.G.d();
                um4Var.H.d();
                um4Var.R = false;
                um4Var.b.T();
                gl.r(um4Var.T);
            }
        }
        if (um4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            um4Var.F = rawY;
            hsa hsaVar = um4Var.G;
            if (hsaVar.f) {
                hsaVar.m.i = rawX;
            } else {
                um4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            um4Var.v();
            if (um4Var.d) {
                um4Var.j.setAlpha(1.0f - (bwe.a(um4Var.h() / (um4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        um4 um4Var = this.d;
        nm4 nm4Var = um4Var.V;
        if (um4Var.d) {
            um4Var.r();
            return true;
        }
        if (um4Var.y == null) {
            if (um4Var.z) {
                gl.r(nm4Var);
                um4Var.z = false;
            }
            boolean z = !um4Var.x;
            um4Var.x = z;
            um4Var.q(z);
            if (um4Var.x) {
                gl.e3(nm4Var, 2500L);
                um4Var.z = true;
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
