package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class hb7 extends ftc {
    public final dc7 W;

    public hb7(dc7 dc7Var, Context context, zb7 zb7Var) {
        super(context, zb7Var);
        this.W = dc7Var;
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
                    xb7 xb7Var = (xb7) view;
                    if (xb7Var.a == 0) {
                        z = xb7Var.e.i;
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
        if (view instanceof xb7) {
            ((xb7) view).e.U();
        }
    }

    @Override
    public final void w(boolean z) {
        dc7 dc7Var = this.W;
        dc7Var.e.setSelectedTab(dc7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof xb7) {
            ((xb7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof xb7) {
            ((xb7) view2).e.F();
        }
    }
}
