package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class nn9 extends p45 {
    public View a;
    public final e76 b;

    public nn9(e76 e76Var) {
        this.b = e76Var;
    }

    @Override
    public final boolean a() {
        if (((un9) this.b.b).a1 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        un9 un9Var = (un9) this.b.b;
        if (view != null) {
            if (un9Var.X0 != null || un9Var.Y0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                un9Var.s1(view, x, y, true);
                int i = un9Var.Q1;
                if (un9Var.T1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    in9 in9Var = un9Var.X0;
                    if (in9Var != null) {
                        in9Var.d(i, view);
                    } else {
                        jn9 jn9Var = un9Var.Y0;
                        if (jn9Var != null) {
                            jn9Var.f(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                mn9 mn9Var = new mn9(this, view, i, x, y);
                un9Var.U1 = mn9Var;
                cn.h3(mn9Var, ViewConfiguration.getPressedStateDuration());
                i25 i25Var = un9Var.g1;
                if (i25Var != null) {
                    cn.r(i25Var);
                    un9Var.g1 = null;
                    un9Var.P1 = null;
                    un9Var.R1 = false;
                    un9Var.v1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        jn9 jn9Var;
        un9 un9Var = (un9) this.b.b;
        View view = this.a;
        if (view != null && (jn9Var = un9Var.Y0) != null && jn9Var.G(view)) {
            un9Var.Y0.x(this.a, motionEvent.getX(), motionEvent.getY());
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
        un9 un9Var = (un9) this.b.b;
        View view = un9Var.P1;
        if (view != null && (i = un9Var.Q1) != -1) {
            kn9 kn9Var = un9Var.Z0;
            if (kn9Var == null) {
                ln9 ln9Var = un9Var.a1;
                if (ln9Var != null && ln9Var.mo10f(motionEvent.getX() - un9Var.P1.getX(), motionEvent.getY() - un9Var.P1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    un9Var.b1 = true;
                }
            } else if (kn9Var.d(i, view)) {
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
        jn9 jn9Var;
        View view = this.a;
        if (view != null && (jn9Var = ((un9) this.b.b).Y0) != null && jn9Var.G(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        un9 un9Var = (un9) this.b.b;
        View view = un9Var.P1;
        if (view != null) {
            jn9 jn9Var = un9Var.Y0;
            if (jn9Var != null && jn9Var.G(view)) {
                this.a = un9Var.P1;
                return false;
            }
            b(un9Var.P1, motionEvent);
        }
        return false;
    }
}
