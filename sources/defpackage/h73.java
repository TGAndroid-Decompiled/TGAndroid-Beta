package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class h73 extends ImageView {
    public final byte a = 0;
    public Object b;
    public final ViewGroup c;

    public h73(j73 j73Var, Context context, nz3 nz3Var) {
        super(context);
        this.c = j73Var;
        this.b = nz3Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                j73 j73Var = (j73) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (j73Var.n || j73Var.f)) {
                    j73Var.n = false;
                    j73Var.f = false;
                    removeCallbacks(j73Var.r);
                    removeCallbacks(j73Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((nz3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public h73(r99 r99Var, Context context) {
        super(context);
        this.c = r99Var;
    }
}
