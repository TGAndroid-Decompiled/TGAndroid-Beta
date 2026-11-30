package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class r53 extends ImageView {
    public final byte a = 1;
    public Object b;
    public final ViewGroup c;

    public r53(t53 t53Var, Context context, hk4 hk4Var) {
        super(context);
        this.c = t53Var;
        this.b = hk4Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                t53 t53Var = (t53) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (t53Var.n || t53Var.f)) {
                    t53Var.n = false;
                    t53Var.f = false;
                    removeCallbacks(t53Var.r);
                    removeCallbacks(t53Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((hk4) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public r53(q69 q69Var, Context context) {
        super(context);
        this.c = q69Var;
    }
}
