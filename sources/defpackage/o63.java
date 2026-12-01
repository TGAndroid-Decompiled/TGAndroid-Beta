package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class o63 extends ImageView {
    public final byte a = 0;
    public Object b;
    public final ViewGroup c;

    public o63(q63 q63Var, Context context, sq3 sq3Var) {
        super(context);
        this.c = q63Var;
        this.b = sq3Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                q63 q63Var = (q63) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (q63Var.n || q63Var.f)) {
                    q63Var.n = false;
                    q63Var.f = false;
                    removeCallbacks(q63Var.r);
                    removeCallbacks(q63Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((sq3) this.b).a).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public o63(w89 w89Var, Context context) {
        super(context);
        this.c = w89Var;
    }
}
