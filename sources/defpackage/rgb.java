package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class rgb extends ix4 {
    public final tgb a;

    public rgb(tgb tgbVar) {
        this.a = tgbVar;
    }

    @Override
    public final boolean a() {
        zfb zfbVar;
        ugb ugbVar = this.a.u0;
        if (ugbVar.g0 == 0 && (zfbVar = ugbVar.C0) != null && !ugbVar.T1 && zfbVar.isInited() && !ugbVar.Q1 && !ugbVar.P0.y0) {
            wy9 wy9Var = ugbVar.E0;
            if ((wy9Var == null || (!wy9Var.y.i && !wy9Var.M)) && !ugbVar.I() && ugbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        ugb ugbVar = this.a.u0;
        zfb zfbVar = ugbVar.C0;
        if (zfbVar != null && !ugbVar.T1 && !ugbVar.Q1 && zfbVar.isInited() && ugbVar.g0 == 0 && ugbVar.P1 != -1) {
            ugbVar.C0.switchCamera();
            ugbVar.P0.d(180.0f);
            fg7.e1().edit().putBoolean("stories_camera", ugbVar.C0.isFrontface()).apply();
            if (ugbVar.q0()) {
                ugbVar.s.c(null);
                return true;
            }
            ugbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        zfb zfbVar = this.a.u0.C0;
        if (zfbVar != null) {
            zfbVar.O = null;
            zfbVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        tgb tgbVar = this.a;
        tgbVar.s0 = 0.0f;
        tgbVar.t0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        wy9 wy9Var;
        zfb zfbVar;
        j9d j9dVar;
        igb igbVar;
        boolean z;
        boolean z2;
        tgb tgbVar = this.a;
        ugb ugbVar = tgbVar.u0;
        ValueAnimator valueAnimator = ugbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((wy9Var = ugbVar.E0) != null && (wy9Var.y.i || wy9Var.M)) || ugbVar.P0.y0 || (((zfbVar = ugbVar.C0) != null && zfbVar.s) || tgbVar.q0 || (((j9dVar = ugbVar.W0) != null && (j9dVar.G || j9dVar.H)) || ugbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        tgbVar.o0 = true;
        if (ugbVar.X) {
            if (Math.abs(ugbVar.r.a) >= gl.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || ugbVar.L > 0.4f) {
                    ugbVar.p(true);
                } else {
                    ugbVar.c();
                }
            } else if (ugbVar.N0 != null && !ugbVar.M0 && ugbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!ugbVar.N0.d.canScrollVertically(-1) || !ugbVar.L0)) {
                    if (!ugbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ugbVar.d(z2);
                } else {
                    if (!ugbVar.R1 && ugbVar.N0.getTranslationY() < ugbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ugbVar.d(z);
                }
            }
            ugbVar.M0 = false;
            ugbVar.X = false;
            ugbVar.Y = false;
            if (z3 && (igbVar = ugbVar.B0) != null) {
                igbVar.a();
            }
            return z3;
        }
        z3 = false;
        ugbVar.M0 = false;
        ugbVar.X = false;
        ugbVar.Y = false;
        if (z3) {
            igbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rgb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        zfb zfbVar = this.a.u0.C0;
        if (zfbVar != null) {
            it3 it3Var = zfbVar.O;
            if (it3Var != null) {
                it3Var.run();
                zfbVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ugb ugbVar = this.a.u0;
        ugbVar.X = false;
        ugbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!ugbVar.I() || motionEvent.getY() >= ugbVar.N0.h()) {
            return false;
        }
        ugbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
