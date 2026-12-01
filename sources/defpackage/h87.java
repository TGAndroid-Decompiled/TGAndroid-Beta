package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class h87 extends xnc {
    public final c97 W;

    public h87(c97 c97Var, Context context, y87 y87Var) {
        super(context, y87Var);
        this.W = c97Var;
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
                    w87 w87Var = (w87) view;
                    if (w87Var.a == 0) {
                        z = w87Var.e.i;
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
        if (view instanceof w87) {
            ((w87) view).e.U();
        }
    }

    @Override
    public final void v(boolean z) {
        c97 c97Var = this.W;
        c97Var.e.setSelectedTab(c97Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof w87) {
            ((w87) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof w87) {
            ((w87) view2).e.F();
        }
    }
}
