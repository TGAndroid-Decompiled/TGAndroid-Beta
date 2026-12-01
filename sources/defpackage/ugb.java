package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class ugb implements GestureDetector.OnGestureListener {
    public final khb a;

    public ugb(khb khbVar) {
        this.a = khbVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        khb khbVar = this.a;
        khbVar.g1 = false;
        if (khbVar.v(khbVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        khb khbVar = this.a;
        if (khbVar.a0 != 0.0f && khbVar.u1 == null && f2 < -1000.0f && !khbVar.b0) {
            khbVar.b0 = true;
            try {
                khbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            khbVar.R();
        }
        if (khbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                khbVar.k(true);
            } else if (f2 > 1000.0f) {
                khbVar.k(false);
            } else {
                if (khbVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                khbVar.k(z);
            }
        }
        khbVar.g1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        h31 h31Var;
        khb khbVar = this.a;
        if (!khbVar.k0) {
            return false;
        }
        if (khbVar.m0) {
            khbVar.a0 += f2;
            float M = gl.M(200.0f);
            if (khbVar.a0 > M && !khbVar.b0) {
                khbVar.b0 = true;
                khbVar.R();
                try {
                    khbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            khbVar.e0 = Utilities.i(khbVar.a0 / M, 1.0f, 0.0f);
            if (khbVar.o0.getCurrentPeerView() != null) {
                khbVar.o0.getCurrentPeerView().invalidate();
            }
            if (khbVar.a0 < 0.0f) {
                khbVar.a0 = 0.0f;
                khbVar.m0 = false;
            }
            return true;
        }
        if (khbVar.d0) {
            float f4 = khbVar.f0;
            if (f4 > khbVar.x.c && f2 > 0.0f) {
                khbVar.f0 = (0.05f * f2) + f4;
            } else {
                khbVar.f0 = f4 + f2;
            }
            ygb ygbVar = khbVar.s;
            h31 h31Var2 = h31.x;
            if (h31Var2 != null && h31Var2.h == ygbVar) {
                h31Var2.b();
            }
            if (khbVar.o0.getCurrentPeerView() != null) {
                khbVar.o0.getCurrentPeerView().invalidate();
            }
            khbVar.w.invalidate();
            if (khbVar.f0 < 0.0f) {
                khbVar.f0 = 0.0f;
                khbVar.d0 = false;
            }
            return true;
        }
        if (khbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && khbVar.X > 0.0f) || (f5 < 0.0f && khbVar.X < 0.0f)) {
                f3 = 0.3f;
                khbVar.X -= f2 * f3;
                ygb ygbVar2 = khbVar.s;
                h31Var = h31.x;
                if (h31Var != null && h31Var.h == ygbVar2) {
                    h31Var.b();
                }
                khbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        khbVar.X -= f2 * f3;
        ygb ygbVar22 = khbVar.s;
        h31Var = h31.x;
        if (h31Var != null) {
            h31Var.b();
        }
        khbVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ua8 currentPeerView;
        boolean z;
        khb khbVar = this.a;
        if (khbVar.f0 == 0.0f && khbVar.g0) {
            if (!khbVar.y && !khbVar.L0 && !khbVar.m1 && !khbVar.i1 && !khbVar.j1) {
                ua8 w = khbVar.w();
                if (w == null || !w.E1.f) {
                    if (motionEvent.getX() > khbVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ua8 currentPeerView2 = khbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.Z0(z)) {
                        if (!khbVar.o0.E(z)) {
                            if (z) {
                                khbVar.o(true);
                                return false;
                            }
                            jhb jhbVar = khbVar.A0;
                            if (jhbVar != null) {
                                jhbVar.loopBack();
                                return false;
                            }
                        } else {
                            ahb ahbVar = khbVar.o0;
                            ahbVar.M0 = true;
                            ahbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            woa woaVar = ahbVar.N0;
                            gl.r(woaVar);
                            gl.e3(woaVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                ahb ahbVar2 = khbVar.o0;
                if (ahbVar2 != null && (currentPeerView = ahbVar2.getCurrentPeerView()) != null) {
                    currentPeerView.i0();
                }
            }
        }
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
