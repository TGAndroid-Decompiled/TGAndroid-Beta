package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class tfb implements GestureDetector.OnGestureListener {
    public final jgb a;

    public tfb(jgb jgbVar) {
        this.a = jgbVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        jgb jgbVar = this.a;
        jgbVar.g1 = false;
        if (jgbVar.v(jgbVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        jgb jgbVar = this.a;
        if (jgbVar.a0 != 0.0f && jgbVar.u1 == null && f2 < -1000.0f && !jgbVar.b0) {
            jgbVar.b0 = true;
            try {
                jgbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            jgbVar.R();
        }
        if (jgbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                jgbVar.k(true);
            } else if (f2 > 1000.0f) {
                jgbVar.k(false);
            } else {
                if (jgbVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                jgbVar.k(z);
            }
        }
        jgbVar.g1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        w21 w21Var;
        jgb jgbVar = this.a;
        if (!jgbVar.k0) {
            return false;
        }
        if (jgbVar.m0) {
            jgbVar.a0 += f2;
            float M = hl.M(200.0f);
            if (jgbVar.a0 > M && !jgbVar.b0) {
                jgbVar.b0 = true;
                jgbVar.R();
                try {
                    jgbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            jgbVar.e0 = Utilities.i(jgbVar.a0 / M, 1.0f, 0.0f);
            if (jgbVar.o0.getCurrentPeerView() != null) {
                jgbVar.o0.getCurrentPeerView().invalidate();
            }
            if (jgbVar.a0 < 0.0f) {
                jgbVar.a0 = 0.0f;
                jgbVar.m0 = false;
            }
            return true;
        }
        if (jgbVar.d0) {
            float f4 = jgbVar.f0;
            if (f4 > jgbVar.x.c && f2 > 0.0f) {
                jgbVar.f0 = (0.05f * f2) + f4;
            } else {
                jgbVar.f0 = f4 + f2;
            }
            xfb xfbVar = jgbVar.s;
            w21 w21Var2 = w21.x;
            if (w21Var2 != null && w21Var2.h == xfbVar) {
                w21Var2.b();
            }
            if (jgbVar.o0.getCurrentPeerView() != null) {
                jgbVar.o0.getCurrentPeerView().invalidate();
            }
            jgbVar.w.invalidate();
            if (jgbVar.f0 < 0.0f) {
                jgbVar.f0 = 0.0f;
                jgbVar.d0 = false;
            }
            return true;
        }
        if (jgbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && jgbVar.X > 0.0f) || (f5 < 0.0f && jgbVar.X < 0.0f)) {
                f3 = 0.3f;
                jgbVar.X -= f2 * f3;
                xfb xfbVar2 = jgbVar.s;
                w21Var = w21.x;
                if (w21Var != null && w21Var.h == xfbVar2) {
                    w21Var.b();
                }
                jgbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        jgbVar.X -= f2 * f3;
        xfb xfbVar22 = jgbVar.s;
        w21Var = w21.x;
        if (w21Var != null) {
            w21Var.b();
        }
        jgbVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        t98 currentPeerView;
        boolean z;
        jgb jgbVar = this.a;
        if (jgbVar.f0 == 0.0f && jgbVar.g0) {
            if (!jgbVar.y && !jgbVar.L0 && !jgbVar.m1 && !jgbVar.i1 && !jgbVar.j1) {
                t98 w = jgbVar.w();
                if (w == null || !w.E1.f) {
                    if (motionEvent.getX() > jgbVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    t98 currentPeerView2 = jgbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.Z0(z)) {
                        if (!jgbVar.o0.E(z)) {
                            if (z) {
                                jgbVar.o(true);
                                return false;
                            }
                            igb igbVar = jgbVar.A0;
                            if (igbVar != null) {
                                igbVar.loopBack();
                                return false;
                            }
                        } else {
                            zfb zfbVar = jgbVar.o0;
                            zfbVar.M0 = true;
                            zfbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            mqa mqaVar = zfbVar.N0;
                            hl.r(mqaVar);
                            hl.e3(mqaVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                zfb zfbVar2 = jgbVar.o0;
                if (zfbVar2 != null && (currentPeerView = zfbVar2.getCurrentPeerView()) != null) {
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
