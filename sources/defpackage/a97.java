package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class a97 extends woc {
    public final v97 W;

    public a97(v97 v97Var, Context context, r97 r97Var) {
        super(context, r97Var);
        this.W = v97Var;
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
                    p97 p97Var = (p97) view;
                    if (p97Var.a == 0) {
                        z = p97Var.e.i;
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
        return A(motionEvent);
    }

    @Override
    public final void t() {
        View view = this.e[0];
        if (view instanceof p97) {
            ((p97) view).e.U();
        }
    }

    @Override
    public final void v(boolean z) {
        v97 v97Var = this.W;
        v97Var.e.setSelectedTab(v97Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof p97) {
            ((p97) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof p97) {
            ((p97) view2).e.F();
        }
    }
}
