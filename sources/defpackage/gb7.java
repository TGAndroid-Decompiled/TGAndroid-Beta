package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class gb7 extends dtc {
    public final cc7 W;

    public gb7(cc7 cc7Var, Context context, yb7 yb7Var) {
        super(context, yb7Var);
        this.W = cc7Var;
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
                    wb7 wb7Var = (wb7) view;
                    if (wb7Var.a == 0) {
                        z = wb7Var.e.i;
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
        if (view instanceof wb7) {
            ((wb7) view).e.U();
        }
    }

    @Override
    public final void w(boolean z) {
        cc7 cc7Var = this.W;
        cc7Var.e.setSelectedTab(cc7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof wb7) {
            ((wb7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof wb7) {
            ((wb7) view2).e.F();
        }
    }
}
