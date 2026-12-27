package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class ho9 extends m45 {
    public View a;
    public final z66 b;

    public ho9(z66 z66Var) {
        this.b = z66Var;
    }

    @Override
    public final boolean a() {
        if (((oo9) this.b.b).a1 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        oo9 oo9Var = (oo9) this.b.b;
        if (view != null) {
            if (oo9Var.X0 != null || oo9Var.Y0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                oo9Var.s1(view, x, y, true);
                int i = oo9Var.Q1;
                if (oo9Var.T1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    co9 co9Var = oo9Var.X0;
                    if (co9Var != null) {
                        co9Var.e(i, view);
                    } else {
                        do9 do9Var = oo9Var.Y0;
                        if (do9Var != null) {
                            do9Var.d(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                go9 go9Var = new go9(this, view, i, x, y);
                oo9Var.U1 = go9Var;
                an.i3(go9Var, ViewConfiguration.getPressedStateDuration());
                e25 e25Var = oo9Var.g1;
                if (e25Var != null) {
                    an.r(e25Var);
                    oo9Var.g1 = null;
                    oo9Var.P1 = null;
                    oo9Var.R1 = false;
                    oo9Var.v1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        do9 do9Var;
        oo9 oo9Var = (oo9) this.b.b;
        View view = this.a;
        if (view != null && (do9Var = oo9Var.Y0) != null && do9Var.u(view)) {
            oo9Var.Y0.q(this.a, motionEvent.getX(), motionEvent.getY());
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
        oo9 oo9Var = (oo9) this.b.b;
        View view = oo9Var.P1;
        if (view != null && (i = oo9Var.Q1) != -1) {
            eo9 eo9Var = oo9Var.Z0;
            if (eo9Var == null) {
                fo9 fo9Var = oo9Var.a1;
                if (fo9Var != null && fo9Var.mo9d(motionEvent.getX() - oo9Var.P1.getX(), motionEvent.getY() - oo9Var.P1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    oo9Var.b1 = true;
                }
            } else if (eo9Var.e(i, view)) {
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
        do9 do9Var;
        View view = this.a;
        if (view != null && (do9Var = ((oo9) this.b.b).Y0) != null && do9Var.u(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        oo9 oo9Var = (oo9) this.b.b;
        View view = oo9Var.P1;
        if (view != null) {
            do9 do9Var = oo9Var.Y0;
            if (do9Var != null && do9Var.u(view)) {
                this.a = oo9Var.P1;
                return false;
            }
            b(oo9Var.P1, motionEvent);
        }
        return false;
    }
}
