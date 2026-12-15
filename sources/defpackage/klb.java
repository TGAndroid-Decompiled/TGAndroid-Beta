package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class klb extends hz4 {
    public final mlb a;

    public klb(mlb mlbVar) {
        this.a = mlbVar;
    }

    @Override
    public final boolean a() {
        skb skbVar;
        nlb nlbVar = this.a.f0;
        if (nlbVar.g0 == 0 && (skbVar = nlbVar.C0) != null && !nlbVar.T1 && skbVar.isInited() && !nlbVar.Q1 && !nlbVar.P0.y0) {
            x2a x2aVar = nlbVar.E0;
            if ((x2aVar == null || (!x2aVar.y.i && !x2aVar.M)) && !nlbVar.I() && nlbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        nlb nlbVar = this.a.f0;
        skb skbVar = nlbVar.C0;
        if (skbVar != null && !nlbVar.T1 && !nlbVar.Q1 && skbVar.isInited() && nlbVar.g0 == 0 && nlbVar.P1 != -1) {
            nlbVar.C0.switchCamera();
            nlbVar.P0.d(180.0f);
            ij7.e1().edit().putBoolean("stories_camera", nlbVar.C0.isFrontface()).apply();
            if (nlbVar.q0()) {
                nlbVar.s.c(null);
                return true;
            }
            nlbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        skb skbVar = this.a.f0.C0;
        if (skbVar != null) {
            skbVar.O = null;
            skbVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        mlb mlbVar = this.a;
        mlbVar.d0 = 0.0f;
        mlbVar.e0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        x2a x2aVar;
        skb skbVar;
        hed hedVar;
        blb blbVar;
        boolean z;
        boolean z2;
        mlb mlbVar = this.a;
        nlb nlbVar = mlbVar.f0;
        ValueAnimator valueAnimator = nlbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((x2aVar = nlbVar.E0) != null && (x2aVar.y.i || x2aVar.M)) || nlbVar.P0.y0 || (((skbVar = nlbVar.C0) != null && skbVar.s) || mlbVar.b0 || (((hedVar = nlbVar.W0) != null && (hedVar.G || hedVar.H)) || nlbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        mlbVar.W = true;
        if (nlbVar.X) {
            if (Math.abs(nlbVar.r.a) >= bm.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || nlbVar.L > 0.4f) {
                    nlbVar.p(true);
                } else {
                    nlbVar.c();
                }
            } else if (nlbVar.N0 != null && !nlbVar.M0 && nlbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!nlbVar.N0.d.canScrollVertically(-1) || !nlbVar.L0)) {
                    if (!nlbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    nlbVar.d(z2);
                } else {
                    if (!nlbVar.R1 && nlbVar.N0.getTranslationY() < nlbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nlbVar.d(z);
                }
            }
            nlbVar.M0 = false;
            nlbVar.X = false;
            nlbVar.Y = false;
            if (z3 && (blbVar = nlbVar.B0) != null) {
                blbVar.a();
            }
            return z3;
        }
        z3 = false;
        nlbVar.M0 = false;
        nlbVar.X = false;
        nlbVar.Y = false;
        if (z3) {
            blbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.klb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        skb skbVar = this.a.f0.C0;
        if (skbVar != null) {
            xu3 xu3Var = skbVar.O;
            if (xu3Var != null) {
                xu3Var.run();
                skbVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        nlb nlbVar = this.a.f0;
        nlbVar.X = false;
        nlbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!nlbVar.I() || motionEvent.getY() >= nlbVar.N0.h()) {
            return false;
        }
        nlbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
