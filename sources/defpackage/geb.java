package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class geb extends qv4 {
    public final ieb a;

    public geb(ieb iebVar) {
        this.a = iebVar;
    }

    @Override
    public final boolean a() {
        odb odbVar;
        jeb jebVar = this.a.o0;
        if (jebVar.g0 == 0 && (odbVar = jebVar.C0) != null && !jebVar.T1 && odbVar.isInited() && !jebVar.Q1 && !jebVar.P0.y0) {
            mw9 mw9Var = jebVar.E0;
            if ((mw9Var == null || (!mw9Var.y.i && !mw9Var.M)) && !jebVar.I() && jebVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        jeb jebVar = this.a.o0;
        odb odbVar = jebVar.C0;
        if (odbVar != null && !jebVar.T1 && !jebVar.Q1 && odbVar.isInited() && jebVar.g0 == 0 && jebVar.P1 != -1) {
            jebVar.C0.switchCamera();
            jebVar.P0.d(180.0f);
            ce7.e1().edit().putBoolean("stories_camera", jebVar.C0.isFrontface()).apply();
            if (jebVar.q0()) {
                jebVar.s.c(null);
                return true;
            }
            jebVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        odb odbVar = this.a.o0.C0;
        if (odbVar != null) {
            odbVar.O = null;
            odbVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        ieb iebVar = this.a;
        iebVar.m0 = 0.0f;
        iebVar.n0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        mw9 mw9Var;
        odb odbVar;
        o6d o6dVar;
        xdb xdbVar;
        boolean z;
        boolean z2;
        ieb iebVar = this.a;
        jeb jebVar = iebVar.o0;
        ValueAnimator valueAnimator = jebVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((mw9Var = jebVar.E0) != null && (mw9Var.y.i || mw9Var.M)) || jebVar.P0.y0 || (((odbVar = jebVar.C0) != null && odbVar.s) || iebVar.k0 || (((o6dVar = jebVar.W0) != null && (o6dVar.G || o6dVar.H)) || jebVar.H())))) {
            return false;
        }
        boolean z3 = true;
        iebVar.i0 = true;
        if (jebVar.X) {
            if (Math.abs(jebVar.r.a) >= gl.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || jebVar.L > 0.4f) {
                    jebVar.p(true);
                } else {
                    jebVar.c();
                }
            } else if (jebVar.N0 != null && !jebVar.M0 && jebVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!jebVar.N0.d.canScrollVertically(-1) || !jebVar.L0)) {
                    if (!jebVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    jebVar.d(z2);
                } else {
                    if (!jebVar.R1 && jebVar.N0.getTranslationY() < jebVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jebVar.d(z);
                }
            }
            jebVar.M0 = false;
            jebVar.X = false;
            jebVar.Y = false;
            if (z3 && (xdbVar = jebVar.B0) != null) {
                xdbVar.a();
            }
            return z3;
        }
        z3 = false;
        jebVar.M0 = false;
        jebVar.X = false;
        jebVar.Y = false;
        if (z3) {
            xdbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.geb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        odb odbVar = this.a.o0.C0;
        if (odbVar != null) {
            js3 js3Var = odbVar.O;
            if (js3Var != null) {
                js3Var.run();
                odbVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        jeb jebVar = this.a.o0;
        jebVar.X = false;
        jebVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!jebVar.I() || motionEvent.getY() >= jebVar.N0.g()) {
            return false;
        }
        jebVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
