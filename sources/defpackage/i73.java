package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class i73 extends ImageView {
    public final byte a = 0;
    public Object b;
    public final ViewGroup c;

    public i73(k73 k73Var, Context context, oz3 oz3Var) {
        super(context);
        this.c = k73Var;
        this.b = oz3Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                k73 k73Var = (k73) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (k73Var.n || k73Var.f)) {
                    k73Var.n = false;
                    k73Var.f = false;
                    removeCallbacks(k73Var.r);
                    removeCallbacks(k73Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((oz3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public i73(s99 s99Var, Context context) {
        super(context);
        this.c = s99Var;
    }
}
