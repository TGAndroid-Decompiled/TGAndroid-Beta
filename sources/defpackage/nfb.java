package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class nfb extends lw4 {
    public final pfb a;

    public nfb(pfb pfbVar) {
        this.a = pfbVar;
    }

    @Override
    public final boolean a() {
        veb vebVar;
        qfb qfbVar = this.a.u0;
        if (qfbVar.g0 == 0 && (vebVar = qfbVar.C0) != null && !qfbVar.T1 && vebVar.isInited() && !qfbVar.Q1 && !qfbVar.P0.y0) {
            ux9 ux9Var = qfbVar.E0;
            if ((ux9Var == null || (!ux9Var.y.i && !ux9Var.M)) && !qfbVar.I() && qfbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        qfb qfbVar = this.a.u0;
        veb vebVar = qfbVar.C0;
        if (vebVar != null && !qfbVar.T1 && !qfbVar.Q1 && vebVar.isInited() && qfbVar.g0 == 0 && qfbVar.P1 != -1) {
            qfbVar.C0.switchCamera();
            qfbVar.P0.d(180.0f);
            ef7.e1().edit().putBoolean("stories_camera", qfbVar.C0.isFrontface()).apply();
            if (qfbVar.q0()) {
                qfbVar.s.c(null);
                return true;
            }
            qfbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        veb vebVar = this.a.u0.C0;
        if (vebVar != null) {
            vebVar.O = null;
            vebVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        pfb pfbVar = this.a;
        pfbVar.s0 = 0.0f;
        pfbVar.t0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ux9 ux9Var;
        veb vebVar;
        g8d g8dVar;
        efb efbVar;
        boolean z;
        boolean z2;
        pfb pfbVar = this.a;
        qfb qfbVar = pfbVar.u0;
        ValueAnimator valueAnimator = qfbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((ux9Var = qfbVar.E0) != null && (ux9Var.y.i || ux9Var.M)) || qfbVar.P0.y0 || (((vebVar = qfbVar.C0) != null && vebVar.s) || pfbVar.q0 || (((g8dVar = qfbVar.W0) != null && (g8dVar.G || g8dVar.H)) || qfbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        pfbVar.o0 = true;
        if (qfbVar.X) {
            if (Math.abs(qfbVar.r.a) >= hl.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || qfbVar.L > 0.4f) {
                    qfbVar.p(true);
                } else {
                    qfbVar.c();
                }
            } else if (qfbVar.N0 != null && !qfbVar.M0 && qfbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!qfbVar.N0.d.canScrollVertically(-1) || !qfbVar.L0)) {
                    if (!qfbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qfbVar.d(z2);
                } else {
                    if (!qfbVar.R1 && qfbVar.N0.getTranslationY() < qfbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qfbVar.d(z);
                }
            }
            qfbVar.M0 = false;
            qfbVar.X = false;
            qfbVar.Y = false;
            if (z3 && (efbVar = qfbVar.B0) != null) {
                efbVar.a();
            }
            return z3;
        }
        z3 = false;
        qfbVar.M0 = false;
        qfbVar.X = false;
        qfbVar.Y = false;
        if (z3) {
            efbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nfb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        veb vebVar = this.a.u0.C0;
        if (vebVar != null) {
            ns3 ns3Var = vebVar.O;
            if (ns3Var != null) {
                ns3Var.run();
                vebVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        qfb qfbVar = this.a.u0;
        qfbVar.X = false;
        qfbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!qfbVar.I() || motionEvent.getY() >= qfbVar.N0.h()) {
            return false;
        }
        qfbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
