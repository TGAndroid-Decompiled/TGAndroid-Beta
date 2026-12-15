package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class db7 extends vsc {
    public final yb7 W;

    public db7(yb7 yb7Var, Context context, ub7 ub7Var) {
        super(context, ub7Var);
        this.W = yb7Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i = 0;
        while (true) {
            View[] viewArr = this.W.f.e;
            if (i < viewArr.length) {
                View view = viewArr[i];
                if (view != null) {
                    sb7 sb7Var = (sb7) view;
                    if (sb7Var.a == 0) {
                        z = sb7Var.e.i;
                        break;
                    }
                }
                i++;
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            return false;
        }
        return B(motionEvent);
    }

    @Override
    public final void t() {
        View view = this.e[0];
        if (view instanceof sb7) {
            ((sb7) view).e.U();
        }
    }

    @Override
    public final void w(boolean z) {
        yb7 yb7Var = this.W;
        yb7Var.e.setSelectedTab(yb7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof sb7) {
            ((sb7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof sb7) {
            ((sb7) view2).e.F();
        }
    }
}
