package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class rp4 extends mz4 {
    public float a;
    public float b;
    public final int c;
    public final up4 d;

    public rp4(up4 up4Var, int i) {
        this.d = up4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        up4 up4Var = this.d;
        if (!up4Var.d && !up4Var.N && !up4Var.K && up4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        up4 up4Var = this.d;
        epc epcVar = up4Var.I;
        gn8 gn8Var = up4Var.b;
        if (up4Var.b() && up4Var.c()) {
            if (motionEvent.getX() >= up4Var.A * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = gn8Var.getDuration();
            long n = gn8Var.n();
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
                epcVar.c(true);
                epcVar.b(!z);
                long j2 = epcVar.o + 10000;
                epcVar.o = j2;
                epcVar.p = ki6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                gn8Var.g(j);
                epcVar.e(0L);
                up4Var.L = ((float) j) / ((float) duration);
                ls1 ls1Var = up4Var.q;
                if (ls1Var != null) {
                    ls1Var.invalidate();
                }
                np4 np4Var = up4Var.o;
                if (np4Var != null) {
                    np4Var.invalidate();
                }
                if (!up4Var.x) {
                    up4Var.x = true;
                    up4Var.q(true);
                    if (!up4Var.z) {
                        up4Var.z = true;
                        bm.g3(up4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        up4 up4Var = this.d;
        if (up4Var.x) {
            for (int i = 1; i < up4Var.k.getChildCount(); i++) {
                View childAt = up4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    up4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = up4Var.E;
        this.b = up4Var.F;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        up4 up4Var = this.d;
        if (up4Var.d && up4Var.u && up4Var.h() > 0.0f && Math.abs(f) > bm.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((up4Var.A / 2.0f) + up4Var.E < bm.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                up4Var.o();
                return true;
            }
        }
        if (!up4Var.u || up4Var.v) {
            return false;
        }
        pza pzaVar = up4Var.G;
        pzaVar.a = f;
        pzaVar.b = up4Var.E;
        pzaVar.c = true;
        pzaVar.m.i = up4.p((f / 7.0f) + f3, up4Var.A);
        up4Var.G.h();
        pza pzaVar2 = up4Var.H;
        pzaVar2.a = f2;
        pzaVar2.b = up4Var.F;
        pzaVar2.c = true;
        pzaVar2.m.i = up4.e((f2 / 10.0f) + f4, up4Var.B);
        up4Var.H.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        up4 up4Var = this.d;
        WindowManager.LayoutParams layoutParams = up4Var.f;
        if (!up4Var.u && up4Var.y == null && !up4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                up4Var.u = true;
                up4Var.G.d();
                up4Var.H.d();
                up4Var.R = false;
                up4Var.b.P0();
                bm.r(up4Var.T);
            }
        }
        if (up4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            up4Var.F = rawY;
            pza pzaVar = up4Var.G;
            if (pzaVar.f) {
                pzaVar.m.i = rawX;
            } else {
                up4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            up4Var.v();
            if (up4Var.d) {
                up4Var.j.setAlpha(1.0f - (q4f.a(up4Var.h() / (up4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        up4 up4Var = this.d;
        op4 op4Var = up4Var.V;
        if (up4Var.d) {
            up4Var.r();
            return true;
        }
        if (up4Var.y == null) {
            if (up4Var.z) {
                bm.r(op4Var);
                up4Var.z = false;
            }
            boolean z = !up4Var.x;
            up4Var.x = z;
            up4Var.q(z);
            if (up4Var.x) {
                bm.g3(op4Var, 2500L);
                up4Var.z = true;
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
