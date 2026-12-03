package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class qhb implements GestureDetector.OnGestureListener {
    public final gib a;

    public qhb(gib gibVar) {
        this.a = gibVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        gib gibVar = this.a;
        gibVar.g1 = false;
        if (gibVar.v(gibVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        gib gibVar = this.a;
        if (gibVar.a0 != 0.0f && gibVar.u1 == null && f2 < -1000.0f && !gibVar.b0) {
            gibVar.b0 = true;
            try {
                gibVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            gibVar.R();
        }
        if (gibVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                gibVar.k(true);
            } else if (f2 > 1000.0f) {
                gibVar.k(false);
            } else {
                if (gibVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                gibVar.k(z);
            }
        }
        gibVar.g1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        t31 t31Var;
        gib gibVar = this.a;
        if (!gibVar.k0) {
            return false;
        }
        if (gibVar.m0) {
            gibVar.a0 += f2;
            float M = ol.M(200.0f);
            if (gibVar.a0 > M && !gibVar.b0) {
                gibVar.b0 = true;
                gibVar.R();
                try {
                    gibVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            gibVar.e0 = Utilities.i(gibVar.a0 / M, 1.0f, 0.0f);
            if (gibVar.o0.getCurrentPeerView() != null) {
                gibVar.o0.getCurrentPeerView().invalidate();
            }
            if (gibVar.a0 < 0.0f) {
                gibVar.a0 = 0.0f;
                gibVar.m0 = false;
            }
            return true;
        }
        if (gibVar.d0) {
            float f4 = gibVar.f0;
            if (f4 > gibVar.x.c && f2 > 0.0f) {
                gibVar.f0 = (0.05f * f2) + f4;
            } else {
                gibVar.f0 = f4 + f2;
            }
            uhb uhbVar = gibVar.s;
            t31 t31Var2 = t31.x;
            if (t31Var2 != null && t31Var2.h == uhbVar) {
                t31Var2.b();
            }
            if (gibVar.o0.getCurrentPeerView() != null) {
                gibVar.o0.getCurrentPeerView().invalidate();
            }
            gibVar.w.invalidate();
            if (gibVar.f0 < 0.0f) {
                gibVar.f0 = 0.0f;
                gibVar.d0 = false;
            }
            return true;
        }
        if (gibVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && gibVar.X > 0.0f) || (f5 < 0.0f && gibVar.X < 0.0f)) {
                f3 = 0.3f;
                gibVar.X -= f2 * f3;
                uhb uhbVar2 = gibVar.s;
                t31Var = t31.x;
                if (t31Var != null && t31Var.h == uhbVar2) {
                    t31Var.b();
                }
                gibVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        gibVar.X -= f2 * f3;
        uhb uhbVar22 = gibVar.s;
        t31Var = t31.x;
        if (t31Var != null) {
            t31Var.b();
        }
        gibVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        nb8 currentPeerView;
        boolean z;
        gib gibVar = this.a;
        if (gibVar.f0 == 0.0f && gibVar.g0) {
            if (!gibVar.y && !gibVar.L0 && !gibVar.m1 && !gibVar.i1 && !gibVar.j1) {
                nb8 x = gibVar.x();
                if (x == null || !x.I1.f) {
                    if (motionEvent.getX() > gibVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nb8 currentPeerView2 = gibVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.b1(z)) {
                        if (!gibVar.o0.E(z)) {
                            if (z) {
                                gibVar.o(true);
                                return false;
                            }
                            fib fibVar = gibVar.A0;
                            if (fibVar != null) {
                                fibVar.loopBack();
                                return false;
                            }
                        } else {
                            whb whbVar = gibVar.o0;
                            whbVar.M0 = true;
                            whbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            opa opaVar = whbVar.N0;
                            ol.r(opaVar);
                            ol.e3(opaVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                whb whbVar2 = gibVar.o0;
                if (whbVar2 != null && (currentPeerView = whbVar2.getCurrentPeerView()) != null) {
                    currentPeerView.k0();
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
