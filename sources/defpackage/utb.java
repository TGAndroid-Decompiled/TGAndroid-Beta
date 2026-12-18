package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class utb implements GestureDetector.OnGestureListener {
    public final kub a;

    public utb(kub kubVar) {
        this.a = kubVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        kub kubVar = this.a;
        kubVar.j1 = false;
        if (kubVar.v(kubVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        kub kubVar = this.a;
        if (kubVar.d0 != 0.0f && kubVar.x1 == null && f2 < -1000.0f && !kubVar.e0) {
            kubVar.e0 = true;
            try {
                kubVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            kubVar.R();
        }
        if (kubVar.i0 != 0.0f) {
            if (f2 < -1000.0f) {
                kubVar.k(true);
            } else if (f2 > 1000.0f) {
                kubVar.k(false);
            } else {
                if (kubVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                kubVar.k(z);
            }
        }
        kubVar.j1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        w41 w41Var;
        kub kubVar = this.a;
        if (!kubVar.n0) {
            return false;
        }
        if (kubVar.p0) {
            kubVar.d0 += f2;
            float M = cm.M(200.0f);
            if (kubVar.d0 > M && !kubVar.e0) {
                kubVar.e0 = true;
                kubVar.R();
                try {
                    kubVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            kubVar.h0 = Utilities.i(kubVar.d0 / M, 1.0f, 0.0f);
            if (kubVar.r0.getCurrentPeerView() != null) {
                kubVar.r0.getCurrentPeerView().invalidate();
            }
            if (kubVar.d0 < 0.0f) {
                kubVar.d0 = 0.0f;
                kubVar.p0 = false;
            }
            return true;
        }
        if (kubVar.g0) {
            float f4 = kubVar.i0;
            if (f4 > kubVar.x.c && f2 > 0.0f) {
                kubVar.i0 = (0.05f * f2) + f4;
            } else {
                kubVar.i0 = f4 + f2;
            }
            ytb ytbVar = kubVar.s;
            w41 w41Var2 = w41.x;
            if (w41Var2 != null && w41Var2.h == ytbVar) {
                w41Var2.b();
            }
            if (kubVar.r0.getCurrentPeerView() != null) {
                kubVar.r0.getCurrentPeerView().invalidate();
            }
            kubVar.w.invalidate();
            if (kubVar.i0 < 0.0f) {
                kubVar.i0 = 0.0f;
                kubVar.g0 = false;
            }
            return true;
        }
        if (kubVar.Z > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && kubVar.a0 > 0.0f) || (f5 < 0.0f && kubVar.a0 < 0.0f)) {
                f3 = 0.3f;
                kubVar.a0 -= f2 * f3;
                ytb ytbVar2 = kubVar.s;
                w41Var = w41.x;
                if (w41Var != null && w41Var.h == ytbVar2) {
                    w41Var.b();
                }
                kubVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        kubVar.a0 -= f2 * f3;
        ytb ytbVar22 = kubVar.s;
        w41Var = w41.x;
        if (w41Var != null) {
            w41Var.b();
        }
        kubVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        xl8 currentPeerView;
        boolean z;
        kub kubVar = this.a;
        if (kubVar.i0 == 0.0f && kubVar.j0) {
            if (!kubVar.y && !kubVar.O0 && !kubVar.p1 && !kubVar.l1 && !kubVar.m1) {
                xl8 x = kubVar.x();
                if (x == null || !x.s1.f) {
                    if (motionEvent.getX() > kubVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xl8 currentPeerView2 = kubVar.r0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (!kubVar.r0.E(z)) {
                            if (z) {
                                kubVar.o(true);
                                return false;
                            }
                            jub jubVar = kubVar.D0;
                            if (jubVar != null) {
                                jubVar.loopBack();
                                return false;
                            }
                        } else {
                            aub aubVar = kubVar.r0;
                            aubVar.P0 = true;
                            aubVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            x1b x1bVar = aubVar.Q0;
                            cm.r(x1bVar);
                            cm.g3(x1bVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                aub aubVar2 = kubVar.r0;
                if (aubVar2 != null && (currentPeerView = aubVar2.getCurrentPeerView()) != null) {
                    currentPeerView.c0();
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
