package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class ogb extends hx4 {
    public final qgb a;

    public ogb(qgb qgbVar) {
        this.a = qgbVar;
    }

    @Override
    public final boolean a() {
        wfb wfbVar;
        rgb rgbVar = this.a.u0;
        if (rgbVar.g0 == 0 && (wfbVar = rgbVar.C0) != null && !rgbVar.T1 && wfbVar.isInited() && !rgbVar.Q1 && !rgbVar.P0.y0) {
            ty9 ty9Var = rgbVar.E0;
            if ((ty9Var == null || (!ty9Var.y.i && !ty9Var.M)) && !rgbVar.I() && rgbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        rgb rgbVar = this.a.u0;
        wfb wfbVar = rgbVar.C0;
        if (wfbVar != null && !rgbVar.T1 && !rgbVar.Q1 && wfbVar.isInited() && rgbVar.g0 == 0 && rgbVar.P1 != -1) {
            rgbVar.C0.switchCamera();
            rgbVar.P0.d(180.0f);
            fg7.e1().edit().putBoolean("stories_camera", rgbVar.C0.isFrontface()).apply();
            if (rgbVar.q0()) {
                rgbVar.s.c(null);
                return true;
            }
            rgbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        wfb wfbVar = this.a.u0.C0;
        if (wfbVar != null) {
            wfbVar.O = null;
            wfbVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        qgb qgbVar = this.a;
        qgbVar.s0 = 0.0f;
        qgbVar.t0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ty9 ty9Var;
        wfb wfbVar;
        g9d g9dVar;
        fgb fgbVar;
        boolean z;
        boolean z2;
        qgb qgbVar = this.a;
        rgb rgbVar = qgbVar.u0;
        ValueAnimator valueAnimator = rgbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((ty9Var = rgbVar.E0) != null && (ty9Var.y.i || ty9Var.M)) || rgbVar.P0.y0 || (((wfbVar = rgbVar.C0) != null && wfbVar.s) || qgbVar.q0 || (((g9dVar = rgbVar.W0) != null && (g9dVar.G || g9dVar.H)) || rgbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        qgbVar.o0 = true;
        if (rgbVar.X) {
            if (Math.abs(rgbVar.r.a) >= gl.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || rgbVar.L > 0.4f) {
                    rgbVar.p(true);
                } else {
                    rgbVar.c();
                }
            } else if (rgbVar.N0 != null && !rgbVar.M0 && rgbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!rgbVar.N0.d.canScrollVertically(-1) || !rgbVar.L0)) {
                    if (!rgbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    rgbVar.d(z2);
                } else {
                    if (!rgbVar.R1 && rgbVar.N0.getTranslationY() < rgbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    rgbVar.d(z);
                }
            }
            rgbVar.M0 = false;
            rgbVar.X = false;
            rgbVar.Y = false;
            if (z3 && (fgbVar = rgbVar.B0) != null) {
                fgbVar.a();
            }
            return z3;
        }
        z3 = false;
        rgbVar.M0 = false;
        rgbVar.X = false;
        rgbVar.Y = false;
        if (z3) {
            fgbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ogb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        wfb wfbVar = this.a.u0.C0;
        if (wfbVar != null) {
            ht3 ht3Var = wfbVar.O;
            if (ht3Var != null) {
                ht3Var.run();
                wfbVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        rgb rgbVar = this.a.u0;
        rgbVar.X = false;
        rgbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!rgbVar.I() || motionEvent.getY() >= rgbVar.N0.h()) {
            return false;
        }
        rgbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
