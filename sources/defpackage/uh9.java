package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class uh9 extends qz4 {
    public View a;
    public final h16 b;

    public uh9(h16 h16Var) {
        this.b = h16Var;
    }

    @Override
    public final boolean a() {
        if (((bi9) this.b.b).X0 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        bi9 bi9Var = (bi9) this.b.b;
        if (view != null) {
            if (bi9Var.U0 != null || bi9Var.V0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                bi9Var.s1(view, x, y, true);
                int i = bi9Var.N1;
                if (bi9Var.Q1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    ph9 ph9Var = bi9Var.U0;
                    if (ph9Var != null) {
                        ph9Var.e(i, view);
                    } else {
                        qh9 qh9Var = bi9Var.V0;
                        if (qh9Var != null) {
                            qh9Var.f(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                th9 th9Var = new th9(this, view, i, x, y);
                bi9Var.R1 = th9Var;
                bm.h3(th9Var, ViewConfiguration.getPressedStateDuration());
                ix4 ix4Var = bi9Var.d1;
                if (ix4Var != null) {
                    bm.r(ix4Var);
                    bi9Var.d1 = null;
                    bi9Var.M1 = null;
                    bi9Var.O1 = false;
                    bi9Var.v1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        qh9 qh9Var;
        bi9 bi9Var = (bi9) this.b.b;
        View view = this.a;
        if (view != null && (qh9Var = bi9Var.V0) != null && qh9Var.v(view)) {
            bi9Var.V0.s(this.a, motionEvent.getX(), motionEvent.getY());
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        int i;
        bi9 bi9Var = (bi9) this.b.b;
        View view = bi9Var.M1;
        if (view != null && (i = bi9Var.N1) != -1) {
            rh9 rh9Var = bi9Var.W0;
            if (rh9Var == null) {
                sh9 sh9Var = bi9Var.X0;
                if (sh9Var != null && sh9Var.mo14f(motionEvent.getX() - bi9Var.M1.getX(), motionEvent.getY() - bi9Var.M1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    bi9Var.Y0 = true;
                }
            } else if (rh9Var.e(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                view.sendAccessibilityEvent(2);
            }
        }
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        qh9 qh9Var;
        View view = this.a;
        if (view != null && (qh9Var = ((bi9) this.b.b).V0) != null && qh9Var.v(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        bi9 bi9Var = (bi9) this.b.b;
        View view = bi9Var.M1;
        if (view != null) {
            qh9 qh9Var = bi9Var.V0;
            if (qh9Var != null && qh9Var.v(view)) {
                this.a = bi9Var.M1;
                return false;
            }
            b(bi9Var.M1, motionEvent);
        }
        return false;
    }
}
