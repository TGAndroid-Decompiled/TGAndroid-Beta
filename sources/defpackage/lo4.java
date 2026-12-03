package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class lo4 extends by4 {
    public float a;
    public float b;
    public final int c;
    public final po4 d;

    public lo4(po4 po4Var, int i) {
        this.d = po4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        po4 po4Var = this.d;
        if (!po4Var.d && !po4Var.N && !po4Var.K && po4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        po4 po4Var = this.d;
        skc skcVar = po4Var.I;
        nj8 nj8Var = po4Var.b;
        if (po4Var.b() && po4Var.c()) {
            if (motionEvent.getX() >= po4Var.A * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = nj8Var.getDuration();
            long k = nj8Var.k();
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
                skcVar.c(true);
                skcVar.b(!z);
                long j2 = skcVar.o + 10000;
                skcVar.o = j2;
                skcVar.p = of6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                nj8Var.d(j);
                skcVar.e(0L);
                po4Var.L = ((float) j) / ((float) duration);
                no4 no4Var = po4Var.q;
                if (no4Var != null) {
                    no4Var.invalidate();
                }
                ho4 ho4Var = po4Var.o;
                if (ho4Var != null) {
                    ho4Var.invalidate();
                }
                if (!po4Var.x) {
                    po4Var.x = true;
                    po4Var.q(true);
                    if (!po4Var.z) {
                        po4Var.z = true;
                        ol.e3(po4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        po4 po4Var = this.d;
        if (po4Var.x) {
            for (int i = 1; i < po4Var.k.getChildCount(); i++) {
                View childAt = po4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    po4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = po4Var.E;
        this.b = po4Var.F;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        po4 po4Var = this.d;
        if (po4Var.d && po4Var.u && po4Var.h() > 0.0f && Math.abs(f) > ol.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((po4Var.A / 2.0f) + po4Var.E < ol.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                po4Var.o();
                return true;
            }
        }
        if (!po4Var.u || po4Var.v) {
            return false;
        }
        mva mvaVar = po4Var.G;
        mvaVar.a = f;
        mvaVar.b = po4Var.E;
        mvaVar.c = true;
        mvaVar.m.i = po4.p((f / 7.0f) + f3, po4Var.A);
        po4Var.G.h();
        mva mvaVar2 = po4Var.H;
        mvaVar2.a = f2;
        mvaVar2.b = po4Var.F;
        mvaVar2.c = true;
        mvaVar2.m.i = po4.e((f2 / 10.0f) + f4, po4Var.B);
        po4Var.H.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        po4 po4Var = this.d;
        WindowManager.LayoutParams layoutParams = po4Var.f;
        if (!po4Var.u && po4Var.y == null && !po4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                po4Var.u = true;
                po4Var.G.d();
                po4Var.H.d();
                po4Var.R = false;
                po4Var.b.R();
                ol.r(po4Var.T);
            }
        }
        if (po4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            po4Var.F = rawY;
            mva mvaVar = po4Var.G;
            if (mvaVar.f) {
                mvaVar.m.i = rawX;
            } else {
                po4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            po4Var.v();
            if (po4Var.d) {
                po4Var.j.setAlpha(1.0f - (yze.a(po4Var.h() / (po4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        po4 po4Var = this.d;
        io4 io4Var = po4Var.V;
        if (po4Var.d) {
            po4Var.r();
            return true;
        }
        if (po4Var.y == null) {
            if (po4Var.z) {
                ol.r(io4Var);
                po4Var.z = false;
            }
            boolean z = !po4Var.x;
            po4Var.x = z;
            po4Var.q(z);
            if (po4Var.x) {
                ol.e3(io4Var, 2500L);
                po4Var.z = true;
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
