package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class jb7 extends htc {
    public final fc7 W;

    public jb7(fc7 fc7Var, Context context, bc7 bc7Var) {
        super(context, bc7Var);
        this.W = fc7Var;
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
                    zb7 zb7Var = (zb7) view;
                    if (zb7Var.a == 0) {
                        z = zb7Var.e.i;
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
        if (view instanceof zb7) {
            ((zb7) view).e.U();
        }
    }

    @Override
    public final void w(boolean z) {
        fc7 fc7Var = this.W;
        fc7Var.e.setSelectedTab(fc7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof zb7) {
            ((zb7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof zb7) {
            ((zb7) view2).e.F();
        }
    }
}
