package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class vg9 extends m05 {
    public View a;
    public final i16 b;

    public vg9(i16 i16Var) {
        this.b = i16Var;
    }

    @Override
    public final boolean a() {
        if (((ch9) this.b.b).a1 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        ch9 ch9Var = (ch9) this.b.b;
        if (view != null) {
            if (ch9Var.X0 != null || ch9Var.Y0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ch9Var.s1(view, x, y, true);
                int i = ch9Var.Q1;
                if (ch9Var.T1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    qg9 qg9Var = ch9Var.X0;
                    if (qg9Var != null) {
                        qg9Var.f(i, view);
                    } else {
                        rg9 rg9Var = ch9Var.Y0;
                        if (rg9Var != null) {
                            rg9Var.e(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                ug9 ug9Var = new ug9(this, view, i, x, y);
                ch9Var.U1 = ug9Var;
                nm.i3(ug9Var, ViewConfiguration.getPressedStateDuration());
                fy4 fy4Var = ch9Var.g1;
                if (fy4Var != null) {
                    nm.r(fy4Var);
                    ch9Var.g1 = null;
                    ch9Var.P1 = null;
                    ch9Var.R1 = false;
                    ch9Var.v1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        rg9 rg9Var;
        ch9 ch9Var = (ch9) this.b.b;
        View view = this.a;
        if (view != null && (rg9Var = ch9Var.Y0) != null && rg9Var.z(view)) {
            ch9Var.Y0.r(this.a, motionEvent.getX(), motionEvent.getY());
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
        ch9 ch9Var = (ch9) this.b.b;
        View view = ch9Var.P1;
        if (view != null && (i = ch9Var.Q1) != -1) {
            sg9 sg9Var = ch9Var.Z0;
            if (sg9Var == null) {
                tg9 tg9Var = ch9Var.a1;
                if (tg9Var != null && tg9Var.mo5e(motionEvent.getX() - ch9Var.P1.getX(), motionEvent.getY() - ch9Var.P1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    ch9Var.b1 = true;
                }
            } else if (sg9Var.f(i, view)) {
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
        rg9 rg9Var;
        View view = this.a;
        if (view != null && (rg9Var = ((ch9) this.b.b).Y0) != null && rg9Var.z(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ch9 ch9Var = (ch9) this.b.b;
        View view = ch9Var.P1;
        if (view != null) {
            rg9 rg9Var = ch9Var.Y0;
            if (rg9Var != null && rg9Var.z(view)) {
                this.a = ch9Var.P1;
                return false;
            }
            b(ch9Var.P1, motionEvent);
        }
        return false;
    }
}
