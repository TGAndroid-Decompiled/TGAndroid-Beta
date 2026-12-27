package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class bi7 extends fpe {
    public final xi7 c0;

    public bi7(xi7 xi7Var, Context context, ti7 ti7Var) {
        super(context, ti7Var);
        this.c0 = xi7Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i = 0;
        while (true) {
            View[] viewArr = this.c0.f.e;
            if (i < viewArr.length) {
                View view = viewArr[i];
                if (view != null) {
                    ri7 ri7Var = (ri7) view;
                    if (ri7Var.a == 0) {
                        z = ri7Var.e.i;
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
        if (view instanceof ri7) {
            ((ri7) view).e.U();
        }
    }

    @Override
    public final void v(boolean z) {
        xi7 xi7Var = this.c0;
        xi7Var.e.setSelectedTab(xi7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof ri7) {
            ((ri7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof ri7) {
            ((ri7) view2).e.F();
        }
    }
}
