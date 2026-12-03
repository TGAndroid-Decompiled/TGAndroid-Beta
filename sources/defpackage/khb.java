package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class khb extends by4 {
    public final mhb a;

    public khb(mhb mhbVar) {
        this.a = mhbVar;
    }

    @Override
    public final boolean a() {
        sgb sgbVar;
        nhb nhbVar = this.a.y0;
        if (nhbVar.g0 == 0 && (sgbVar = nhbVar.C0) != null && !nhbVar.T1 && sgbVar.isInited() && !nhbVar.Q1 && !nhbVar.P0.y0) {
            mz9 mz9Var = nhbVar.E0;
            if ((mz9Var == null || (!mz9Var.y.i && !mz9Var.M)) && !nhbVar.I() && nhbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        nhb nhbVar = this.a.y0;
        sgb sgbVar = nhbVar.C0;
        if (sgbVar != null && !nhbVar.T1 && !nhbVar.Q1 && sgbVar.isInited() && nhbVar.g0 == 0 && nhbVar.P1 != -1) {
            nhbVar.C0.switchCamera();
            nhbVar.P0.d(180.0f);
            yg7.e1().edit().putBoolean("stories_camera", nhbVar.C0.isFrontface()).apply();
            if (nhbVar.q0()) {
                nhbVar.s.c(null);
                return true;
            }
            nhbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        sgb sgbVar = this.a.y0.C0;
        if (sgbVar != null) {
            sgbVar.O = null;
            sgbVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        mhb mhbVar = this.a;
        mhbVar.w0 = 0.0f;
        mhbVar.x0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        mz9 mz9Var;
        sgb sgbVar;
        iad iadVar;
        bhb bhbVar;
        boolean z;
        boolean z2;
        mhb mhbVar = this.a;
        nhb nhbVar = mhbVar.y0;
        ValueAnimator valueAnimator = nhbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((mz9Var = nhbVar.E0) != null && (mz9Var.y.i || mz9Var.M)) || nhbVar.P0.y0 || (((sgbVar = nhbVar.C0) != null && sgbVar.s) || mhbVar.u0 || (((iadVar = nhbVar.W0) != null && (iadVar.G || iadVar.H)) || nhbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        mhbVar.s0 = true;
        if (nhbVar.X) {
            if (Math.abs(nhbVar.r.a) >= ol.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || nhbVar.L > 0.4f) {
                    nhbVar.p(true);
                } else {
                    nhbVar.c();
                }
            } else if (nhbVar.N0 != null && !nhbVar.M0 && nhbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!nhbVar.N0.d.canScrollVertically(-1) || !nhbVar.L0)) {
                    if (!nhbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    nhbVar.d(z2);
                } else {
                    if (!nhbVar.R1 && nhbVar.N0.getTranslationY() < nhbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nhbVar.d(z);
                }
            }
            nhbVar.M0 = false;
            nhbVar.X = false;
            nhbVar.Y = false;
            if (z3 && (bhbVar = nhbVar.B0) != null) {
                bhbVar.a();
            }
            return z3;
        }
        z3 = false;
        nhbVar.M0 = false;
        nhbVar.X = false;
        nhbVar.Y = false;
        if (z3) {
            bhbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.khb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        sgb sgbVar = this.a.y0.C0;
        if (sgbVar != null) {
            bu3 bu3Var = sgbVar.O;
            if (bu3Var != null) {
                bu3Var.run();
                sgbVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        nhb nhbVar = this.a.y0;
        nhbVar.X = false;
        nhbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!nhbVar.I() || motionEvent.getY() >= nhbVar.N0.h()) {
            return false;
        }
        nhbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
