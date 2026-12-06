package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class vd9 extends ry4 {
    public View a;
    public final ty5 b;

    public vd9(ty5 ty5Var) {
        this.b = ty5Var;
    }

    @Override
    public final boolean a() {
        if (((ce9) this.b.b).X0 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        ce9 ce9Var = (ce9) this.b.b;
        if (view != null) {
            if (ce9Var.U0 != null || ce9Var.V0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ce9Var.r1(view, x, y, true);
                int i = ce9Var.N1;
                if (ce9Var.Q1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    qd9 qd9Var = ce9Var.U0;
                    if (qd9Var != null) {
                        qd9Var.d(i, view);
                    } else {
                        rd9 rd9Var = ce9Var.V0;
                        if (rd9Var != null) {
                            rd9Var.c(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                ud9 ud9Var = new ud9(this, view, i, x, y);
                ce9Var.R1 = ud9Var;
                ul.f3(ud9Var, ViewConfiguration.getPressedStateDuration());
                iw4 iw4Var = ce9Var.d1;
                if (iw4Var != null) {
                    ul.r(iw4Var);
                    ce9Var.d1 = null;
                    ce9Var.M1 = null;
                    ce9Var.O1 = false;
                    ce9Var.u1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        rd9 rd9Var;
        ce9 ce9Var = (ce9) this.b.b;
        View view = this.a;
        if (view != null && (rd9Var = ce9Var.V0) != null && rd9Var.o0(view)) {
            ce9Var.V0.Q(this.a, motionEvent.getX(), motionEvent.getY());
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
        ce9 ce9Var = (ce9) this.b.b;
        View view = ce9Var.M1;
        if (view != null && (i = ce9Var.N1) != -1) {
            sd9 sd9Var = ce9Var.W0;
            if (sd9Var == null) {
                td9 td9Var = ce9Var.X0;
                if (td9Var != null && td9Var.mo5c(motionEvent.getX() - ce9Var.M1.getX(), motionEvent.getY() - ce9Var.M1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    ce9Var.Y0 = true;
                }
            } else if (sd9Var.d(i, view)) {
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
        rd9 rd9Var;
        View view = this.a;
        if (view != null && (rd9Var = ((ce9) this.b.b).V0) != null && rd9Var.o0(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ce9 ce9Var = (ce9) this.b.b;
        View view = ce9Var.M1;
        if (view != null) {
            rd9 rd9Var = ce9Var.V0;
            if (rd9Var != null && rd9Var.o0(view)) {
                this.a = ce9Var.M1;
                return false;
            }
            b(ce9Var.M1, motionEvent);
        }
        return false;
    }
}
