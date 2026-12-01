package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class g87 extends boc {
    public final b97 W;

    public g87(b97 b97Var, Context context, x87 x87Var) {
        super(context, x87Var);
        this.W = b97Var;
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
                    v87 v87Var = (v87) view;
                    if (v87Var.a == 0) {
                        z = v87Var.e.i;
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
        if (view instanceof v87) {
            ((v87) view).e.U();
        }
    }

    @Override
    public final void v(boolean z) {
        b97 b97Var = this.W;
        b97Var.e.setSelectedTab(b97Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof v87) {
            ((v87) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof v87) {
            ((v87) view2).e.F();
        }
    }
}
