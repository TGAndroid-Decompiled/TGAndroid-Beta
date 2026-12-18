package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class ah7 extends p3d {
    public final vh7 c0;

    public ah7(vh7 vh7Var, Context context, rh7 rh7Var) {
        super(context, rh7Var);
        this.c0 = vh7Var;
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
                    ph7 ph7Var = (ph7) view;
                    if (ph7Var.a == 0) {
                        z = ph7Var.e.i;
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
    public final void u() {
        View view = this.e[0];
        if (view instanceof ph7) {
            ((ph7) view).e.U();
        }
    }

    @Override
    public final void w(boolean z) {
        vh7 vh7Var = this.c0;
        vh7Var.e.setSelectedTab(vh7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof ph7) {
            ((ph7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof ph7) {
            ((ph7) view2).e.F();
        }
    }
}
