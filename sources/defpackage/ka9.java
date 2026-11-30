package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class ka9 extends lw4 {
    public View a;
    public final kw5 b;

    public ka9(kw5 kw5Var) {
        this.b = kw5Var;
    }

    @Override
    public final boolean a() {
        if (((ra9) this.b.b).X0 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        ra9 ra9Var = (ra9) this.b.b;
        if (view != null) {
            if (ra9Var.U0 != null || ra9Var.V0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ra9Var.n1(view, x, y, true);
                int i = ra9Var.N1;
                if (ra9Var.Q1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    fa9 fa9Var = ra9Var.U0;
                    if (fa9Var != null) {
                        fa9Var.d(i, view);
                    } else {
                        ga9 ga9Var = ra9Var.V0;
                        if (ga9Var != null) {
                            ga9Var.h(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                ja9 ja9Var = new ja9(this, view, i, x, y);
                ra9Var.R1 = ja9Var;
                hl.e3(ja9Var, ViewConfiguration.getPressedStateDuration());
                eu4 eu4Var = ra9Var.d1;
                if (eu4Var != null) {
                    hl.r(eu4Var);
                    ra9Var.d1 = null;
                    ra9Var.M1 = null;
                    ra9Var.O1 = false;
                    ra9Var.q1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        ga9 ga9Var;
        ra9 ra9Var = (ra9) this.b.b;
        View view = this.a;
        if (view != null && (ga9Var = ra9Var.V0) != null && ga9Var.r(view)) {
            ra9Var.V0.m(this.a, motionEvent.getX(), motionEvent.getY());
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
        ra9 ra9Var = (ra9) this.b.b;
        View view = ra9Var.M1;
        if (view != null && (i = ra9Var.N1) != -1) {
            ha9 ha9Var = ra9Var.W0;
            if (ha9Var == null) {
                ia9 ia9Var = ra9Var.X0;
                if (ia9Var != null && ia9Var.mo20h(motionEvent.getX() - ra9Var.M1.getX(), motionEvent.getY() - ra9Var.M1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    ra9Var.Y0 = true;
                }
            } else if (ha9Var.d(i, view)) {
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
        ga9 ga9Var;
        View view = this.a;
        if (view != null && (ga9Var = ((ra9) this.b.b).V0) != null && ga9Var.r(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ra9 ra9Var = (ra9) this.b.b;
        View view = ra9Var.M1;
        if (view != null) {
            ga9 ga9Var = ra9Var.V0;
            if (ga9Var != null && ga9Var.r(view)) {
                this.a = ra9Var.M1;
                return false;
            }
            b(ra9Var.M1, motionEvent);
        }
        return false;
    }
}
