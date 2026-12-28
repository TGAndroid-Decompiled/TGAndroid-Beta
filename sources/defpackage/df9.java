package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class df9 extends l05 {
    public View a;
    public final h16 b;

    public df9(h16 h16Var) {
        this.b = h16Var;
    }

    @Override
    public final boolean a() {
        if (((kf9) this.b.b).a1 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        kf9 kf9Var = (kf9) this.b.b;
        if (view != null) {
            if (kf9Var.X0 != null || kf9Var.Y0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                kf9Var.s1(view, x, y, true);
                int i = kf9Var.Q1;
                if (kf9Var.T1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    ye9 ye9Var = kf9Var.X0;
                    if (ye9Var != null) {
                        ye9Var.f(i, view);
                    } else {
                        ze9 ze9Var = kf9Var.Y0;
                        if (ze9Var != null) {
                            ze9Var.e(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                cf9 cf9Var = new cf9(this, view, i, x, y);
                kf9Var.U1 = cf9Var;
                nm.i3(cf9Var, ViewConfiguration.getPressedStateDuration());
                ey4 ey4Var = kf9Var.g1;
                if (ey4Var != null) {
                    nm.r(ey4Var);
                    kf9Var.g1 = null;
                    kf9Var.P1 = null;
                    kf9Var.R1 = false;
                    kf9Var.v1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        ze9 ze9Var;
        kf9 kf9Var = (kf9) this.b.b;
        View view = this.a;
        if (view != null && (ze9Var = kf9Var.Y0) != null && ze9Var.z(view)) {
            kf9Var.Y0.r(this.a, motionEvent.getX(), motionEvent.getY());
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
        kf9 kf9Var = (kf9) this.b.b;
        View view = kf9Var.P1;
        if (view != null && (i = kf9Var.Q1) != -1) {
            af9 af9Var = kf9Var.Z0;
            if (af9Var == null) {
                bf9 bf9Var = kf9Var.a1;
                if (bf9Var != null && bf9Var.mo11e(motionEvent.getX() - kf9Var.P1.getX(), motionEvent.getY() - kf9Var.P1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    kf9Var.b1 = true;
                }
            } else if (af9Var.f(i, view)) {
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
        ze9 ze9Var;
        View view = this.a;
        if (view != null && (ze9Var = ((kf9) this.b.b).Y0) != null && ze9Var.z(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        kf9 kf9Var = (kf9) this.b.b;
        View view = kf9Var.P1;
        if (view != null) {
            ze9 ze9Var = kf9Var.Y0;
            if (ze9Var != null && ze9Var.z(view)) {
                this.a = kf9Var.P1;
                return false;
            }
            b(kf9Var.P1, motionEvent);
        }
        return false;
    }
}
