package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class jvb extends m45 {
    public final kvb a;

    public jvb(kvb kvbVar) {
        this.a = kvbVar;
    }

    @Override
    public final boolean a() {
        rub rubVar;
        lvb lvbVar = this.a.i0;
        if (lvbVar.j0 == 0 && (rubVar = lvbVar.F0) != null && !lvbVar.W1 && rubVar.isInited() && !lvbVar.T1 && !lvbVar.S0.B0) {
            zba zbaVar = lvbVar.H0;
            if ((zbaVar == null || (!zbaVar.y.i && !zbaVar.P)) && !lvbVar.I() && lvbVar.t2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        lvb lvbVar = this.a.i0;
        rub rubVar = lvbVar.F0;
        if (rubVar != null && !lvbVar.W1 && !lvbVar.T1 && rubVar.isInited() && lvbVar.j0 == 0 && lvbVar.S1 != -1) {
            lvbVar.F0.switchCamera();
            lvbVar.S0.d(180.0f);
            kq7.g1().edit().putBoolean("stories_camera", lvbVar.F0.isFrontface()).apply();
            if (lvbVar.q0()) {
                lvbVar.s.c(null);
                return true;
            }
            lvbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        rub rubVar = this.a.i0.F0;
        if (rubVar != null) {
            rubVar.R = null;
            rubVar.O = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        kvb kvbVar = this.a;
        kvbVar.g0 = 0.0f;
        kvbVar.h0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        zba zbaVar;
        rub rubVar;
        abf abfVar;
        avb avbVar;
        boolean z;
        boolean z2;
        kvb kvbVar = this.a;
        lvb lvbVar = kvbVar.i0;
        ValueAnimator valueAnimator = lvbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((zbaVar = lvbVar.H0) != null && (zbaVar.y.i || zbaVar.P)) || lvbVar.S0.B0 || (((rubVar = lvbVar.F0) != null && rubVar.s) || kvbVar.e0 || (((abfVar = lvbVar.Z0) != null && (abfVar.J || abfVar.K)) || lvbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        kvbVar.c0 = true;
        if (lvbVar.a0) {
            if (Math.abs(lvbVar.r.a) >= an.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || lvbVar.O > 0.4f) {
                    lvbVar.p(true);
                } else {
                    lvbVar.c();
                }
            } else if (lvbVar.Q0 != null && !lvbVar.P0 && lvbVar.S1 != -1) {
                if (Math.abs(f2) > 200.0f && (!lvbVar.Q0.d.canScrollVertically(-1) || !lvbVar.O0)) {
                    if (!lvbVar.U1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    lvbVar.d(z2);
                } else {
                    if (!lvbVar.U1 && lvbVar.Q0.getTranslationY() < lvbVar.Q0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lvbVar.d(z);
                }
            }
            lvbVar.P0 = false;
            lvbVar.a0 = false;
            lvbVar.b0 = false;
            if (z3 && (avbVar = lvbVar.E0) != null) {
                avbVar.a();
            }
            return z3;
        }
        z3 = false;
        lvbVar.P0 = false;
        lvbVar.a0 = false;
        lvbVar.b0 = false;
        if (z3) {
            avbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jvb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        rub rubVar = this.a.i0.F0;
        if (rubVar != null) {
            py3 py3Var = rubVar.R;
            if (py3Var != null) {
                py3Var.run();
                rubVar.R = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        lvb lvbVar = this.a.i0;
        lvbVar.a0 = false;
        lvbVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!lvbVar.I() || motionEvent.getY() >= lvbVar.Q0.h()) {
            return false;
        }
        lvbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
