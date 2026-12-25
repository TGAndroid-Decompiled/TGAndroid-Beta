package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class nu4 extends p45 {
    public float a;
    public float b;
    public final int c;
    public final qu4 d;

    public nu4(qu4 qu4Var, int i) {
        this.d = qu4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        qu4 qu4Var = this.d;
        if (!qu4Var.d && !qu4Var.O && !qu4Var.L && qu4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        qu4 qu4Var = this.d;
        hzc hzcVar = qu4Var.J;
        iu8 iu8Var = qu4Var.b;
        if (qu4Var.b() && qu4Var.c()) {
            if (motionEvent.getX() >= qu4Var.B * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = iu8Var.getDuration();
            long k = iu8Var.k();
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
                hzcVar.c(true);
                hzcVar.b(!z);
                long j2 = hzcVar.o + 10000;
                hzcVar.o = j2;
                hzcVar.p = uo6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                iu8Var.c(j);
                hzcVar.e(0L);
                qu4Var.M = ((float) j) / ((float) duration);
                dd ddVar = qu4Var.r;
                if (ddVar != null) {
                    ddVar.invalidate();
                }
                ju4 ju4Var = qu4Var.p;
                if (ju4Var != null) {
                    ju4Var.invalidate();
                }
                if (!qu4Var.y) {
                    qu4Var.y = true;
                    qu4Var.q(true);
                    if (!qu4Var.A) {
                        qu4Var.A = true;
                        cn.h3(qu4Var.W, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        qu4 qu4Var = this.d;
        if (qu4Var.y) {
            for (int i = 1; i < qu4Var.l.getChildCount(); i++) {
                View childAt = qu4Var.l.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    qu4Var.x = childAt;
                    return true;
                }
            }
        }
        this.a = qu4Var.F;
        this.b = qu4Var.G;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        qu4 qu4Var = this.d;
        if (qu4Var.d && qu4Var.v && qu4Var.h() > 0.0f && Math.abs(f) > cn.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((qu4Var.B / 2.0f) + qu4Var.F < cn.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                qu4Var.o();
                return true;
            }
        }
        if (!qu4Var.v || qu4Var.w) {
            return false;
        }
        h8b h8bVar = qu4Var.H;
        h8bVar.a = f;
        h8bVar.b = qu4Var.F;
        h8bVar.c = true;
        h8bVar.m.i = qu4.p((f / 7.0f) + f3, qu4Var.B);
        qu4Var.H.h();
        h8b h8bVar2 = qu4Var.I;
        h8bVar2.a = f2;
        h8bVar2.b = qu4Var.G;
        h8bVar2.c = true;
        h8bVar2.m.i = qu4.e((f2 / 10.0f) + f4, qu4Var.C);
        qu4Var.I.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        qu4 qu4Var = this.d;
        WindowManager.LayoutParams layoutParams = qu4Var.g;
        if (!qu4Var.v && qu4Var.z == null && !qu4Var.w) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                qu4Var.v = true;
                qu4Var.H.d();
                qu4Var.I.d();
                qu4Var.S = false;
                qu4Var.b.W();
                cn.r(qu4Var.U);
            }
        }
        if (qu4Var.v && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            qu4Var.G = rawY;
            h8b h8bVar = qu4Var.H;
            if (h8bVar.f) {
                h8bVar.m.i = rawX;
            } else {
                qu4Var.F = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            qu4Var.v();
            if (qu4Var.d) {
                qu4Var.k.setAlpha(1.0f - (igf.a(qu4Var.h() / (qu4Var.B / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        qu4 qu4Var = this.d;
        ku4 ku4Var = qu4Var.W;
        if (qu4Var.d) {
            qu4Var.r();
            return true;
        }
        if (qu4Var.z == null) {
            if (qu4Var.A) {
                cn.r(ku4Var);
                qu4Var.A = false;
            }
            boolean z = !qu4Var.y;
            qu4Var.y = z;
            qu4Var.q(z);
            if (qu4Var.y) {
                cn.h3(ku4Var, 2500L);
                qu4Var.A = true;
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
