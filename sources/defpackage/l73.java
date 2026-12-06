package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class l73 extends ImageView {
    public final byte a = 1;
    public Object b;
    public final ViewGroup c;

    public l73(n73 n73Var, Context context, ad3 ad3Var) {
        super(context);
        this.c = n73Var;
        this.b = ad3Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                n73 n73Var = (n73) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (n73Var.n || n73Var.f)) {
                    n73Var.n = false;
                    n73Var.f = false;
                    removeCallbacks(n73Var.r);
                    removeCallbacks(n73Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((ad3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public l73(ib9 ib9Var, Context context) {
        super(context);
        this.c = ib9Var;
    }
}
