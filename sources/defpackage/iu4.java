package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class iu4 extends m45 {
    public float a;
    public float b;
    public final int c;
    public final mu4 d;

    public iu4(mu4 mu4Var, int i) {
        this.d = mu4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        mu4 mu4Var = this.d;
        if (!mu4Var.d && !mu4Var.O && !mu4Var.L && mu4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        mu4 mu4Var = this.d;
        yje yjeVar = mu4Var.J;
        ev8 ev8Var = mu4Var.b;
        if (mu4Var.b() && mu4Var.c()) {
            if (motionEvent.getX() >= mu4Var.B * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = ev8Var.getDuration();
            long j = ev8Var.j();
            if (z) {
                i = 10000;
            } else {
                i = -10000;
            }
            long j2 = i + j;
            if (j2 > duration) {
                j2 = duration;
            } else if (j2 < 0) {
                if (j2 >= -9000) {
                    j2 = 0;
                }
                return true;
            }
            if (j != j2) {
                yjeVar.c(true);
                yjeVar.b(!z);
                long j3 = yjeVar.o + 10000;
                yjeVar.o = j3;
                yjeVar.p = qo6.G((int) (j3 / 1000), "Seconds", new Object[0]);
                ev8Var.c(j2);
                yjeVar.e(0L);
                mu4Var.M = ((float) j2) / ((float) duration);
                dd ddVar = mu4Var.r;
                if (ddVar != null) {
                    ddVar.invalidate();
                }
                eu4 eu4Var = mu4Var.p;
                if (eu4Var != null) {
                    eu4Var.invalidate();
                }
                if (!mu4Var.y) {
                    mu4Var.y = true;
                    mu4Var.q(true);
                    if (!mu4Var.A) {
                        mu4Var.A = true;
                        an.i3(mu4Var.W, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        mu4 mu4Var = this.d;
        if (mu4Var.y) {
            for (int i = 1; i < mu4Var.l.getChildCount(); i++) {
                View childAt = mu4Var.l.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    mu4Var.x = childAt;
                    return true;
                }
            }
        }
        this.a = mu4Var.F;
        this.b = mu4Var.G;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        mu4 mu4Var = this.d;
        if (mu4Var.d && mu4Var.v && mu4Var.h() > 0.0f && Math.abs(f) > an.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((mu4Var.B / 2.0f) + mu4Var.F < an.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                mu4Var.o();
                return true;
            }
        }
        if (!mu4Var.v || mu4Var.w) {
            return false;
        }
        z8b z8bVar = mu4Var.H;
        z8bVar.a = f;
        z8bVar.b = mu4Var.F;
        z8bVar.c = true;
        z8bVar.m.i = mu4.p((f / 7.0f) + f3, mu4Var.B);
        mu4Var.H.h();
        z8b z8bVar2 = mu4Var.I;
        z8bVar2.a = f2;
        z8bVar2.b = mu4Var.G;
        z8bVar2.c = true;
        z8bVar2.m.i = mu4.e((f2 / 10.0f) + f4, mu4Var.C);
        mu4Var.I.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        mu4 mu4Var = this.d;
        WindowManager.LayoutParams layoutParams = mu4Var.g;
        if (!mu4Var.v && mu4Var.z == null && !mu4Var.w) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                mu4Var.v = true;
                mu4Var.H.d();
                mu4Var.I.d();
                mu4Var.S = false;
                mu4Var.b.P();
                an.r(mu4Var.U);
            }
        }
        if (mu4Var.v && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            mu4Var.G = rawY;
            z8b z8bVar = mu4Var.H;
            if (z8bVar.f) {
                z8bVar.m.i = rawX;
            } else {
                mu4Var.F = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            mu4Var.v();
            if (mu4Var.d) {
                mu4Var.k.setAlpha(1.0f - (x0h.a(mu4Var.h() / (mu4Var.B / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        mu4 mu4Var = this.d;
        fu4 fu4Var = mu4Var.W;
        if (mu4Var.d) {
            mu4Var.r();
            return true;
        }
        if (mu4Var.z == null) {
            if (mu4Var.A) {
                an.r(fu4Var);
                mu4Var.A = false;
            }
            boolean z = !mu4Var.y;
            mu4Var.y = z;
            mu4Var.q(z);
            if (mu4Var.y) {
                an.i3(fu4Var, 2500L);
                mu4Var.A = true;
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
