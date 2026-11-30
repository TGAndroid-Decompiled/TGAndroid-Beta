package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class meb implements GestureDetector.OnGestureListener {
    public final cfb a;

    public meb(cfb cfbVar) {
        this.a = cfbVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        cfb cfbVar = this.a;
        cfbVar.g1 = false;
        if (cfbVar.v(cfbVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        cfb cfbVar = this.a;
        if (cfbVar.a0 != 0.0f && cfbVar.u1 == null && f2 < -1000.0f && !cfbVar.b0) {
            cfbVar.b0 = true;
            try {
                cfbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            cfbVar.R();
        }
        if (cfbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                cfbVar.k(true);
            } else if (f2 > 1000.0f) {
                cfbVar.k(false);
            } else {
                if (cfbVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                cfbVar.k(z);
            }
        }
        cfbVar.g1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        w21 w21Var;
        cfb cfbVar = this.a;
        if (!cfbVar.k0) {
            return false;
        }
        if (cfbVar.m0) {
            cfbVar.a0 += f2;
            float M = gl.M(200.0f);
            if (cfbVar.a0 > M && !cfbVar.b0) {
                cfbVar.b0 = true;
                cfbVar.R();
                try {
                    cfbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            cfbVar.e0 = Utilities.i(cfbVar.a0 / M, 1.0f, 0.0f);
            if (cfbVar.o0.getCurrentPeerView() != null) {
                cfbVar.o0.getCurrentPeerView().invalidate();
            }
            if (cfbVar.a0 < 0.0f) {
                cfbVar.a0 = 0.0f;
                cfbVar.m0 = false;
            }
            return true;
        }
        if (cfbVar.d0) {
            float f4 = cfbVar.f0;
            if (f4 > cfbVar.x.c && f2 > 0.0f) {
                cfbVar.f0 = (0.05f * f2) + f4;
            } else {
                cfbVar.f0 = f4 + f2;
            }
            qeb qebVar = cfbVar.s;
            w21 w21Var2 = w21.x;
            if (w21Var2 != null && w21Var2.h == qebVar) {
                w21Var2.b();
            }
            if (cfbVar.o0.getCurrentPeerView() != null) {
                cfbVar.o0.getCurrentPeerView().invalidate();
            }
            cfbVar.w.invalidate();
            if (cfbVar.f0 < 0.0f) {
                cfbVar.f0 = 0.0f;
                cfbVar.d0 = false;
            }
            return true;
        }
        if (cfbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && cfbVar.X > 0.0f) || (f5 < 0.0f && cfbVar.X < 0.0f)) {
                f3 = 0.3f;
                cfbVar.X -= f2 * f3;
                qeb qebVar2 = cfbVar.s;
                w21Var = w21.x;
                if (w21Var != null && w21Var.h == qebVar2) {
                    w21Var.b();
                }
                cfbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        cfbVar.X -= f2 * f3;
        qeb qebVar22 = cfbVar.s;
        w21Var = w21.x;
        if (w21Var != null) {
            w21Var.b();
        }
        cfbVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        m88 currentPeerView;
        boolean z;
        cfb cfbVar = this.a;
        if (cfbVar.f0 == 0.0f && cfbVar.g0) {
            if (!cfbVar.y && !cfbVar.L0 && !cfbVar.m1 && !cfbVar.i1 && !cfbVar.j1) {
                m88 w = cfbVar.w();
                if (w == null || !w.y1.f) {
                    if (motionEvent.getX() > cfbVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    m88 currentPeerView2 = cfbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.Z0(z)) {
                        if (!cfbVar.o0.E(z)) {
                            if (z) {
                                cfbVar.o(true);
                                return false;
                            }
                            bfb bfbVar = cfbVar.A0;
                            if (bfbVar != null) {
                                bfbVar.loopBack();
                                return false;
                            }
                        } else {
                            seb sebVar = cfbVar.o0;
                            sebVar.M0 = true;
                            sebVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            pxa pxaVar = sebVar.N0;
                            gl.r(pxaVar);
                            gl.e3(pxaVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                seb sebVar2 = cfbVar.o0;
                if (sebVar2 != null && (currentPeerView = sebVar2.getCurrentPeerView()) != null) {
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
