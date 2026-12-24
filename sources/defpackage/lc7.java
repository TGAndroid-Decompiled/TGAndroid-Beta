package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class lc7 extends owc {
    public final hd7 W;

    public lc7(hd7 hd7Var, Context context, dd7 dd7Var) {
        super(context, dd7Var);
        this.W = hd7Var;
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
                    bd7 bd7Var = (bd7) view;
                    if (bd7Var.a == 0) {
                        z = bd7Var.e.i;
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
        if (view instanceof bd7) {
            ((bd7) view).e.U();
        }
    }

    @Override
    public final void w(boolean z) {
        hd7 hd7Var = this.W;
        hd7Var.e.setSelectedTab(hd7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof bd7) {
            ((bd7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof bd7) {
            ((bd7) view2).e.F();
        }
    }
}
