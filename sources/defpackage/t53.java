package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class t53 extends ImageView {
    public final byte a = 0;
    public Object b;
    public final ViewGroup c;

    public t53(v53 v53Var, Context context, bj4 bj4Var) {
        super(context);
        this.c = v53Var;
        this.b = bj4Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                v53 v53Var = (v53) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (v53Var.n || v53Var.f)) {
                    v53Var.n = false;
                    v53Var.f = false;
                    removeCallbacks(v53Var.r);
                    removeCallbacks(v53Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((bj4) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public t53(w79 w79Var, Context context) {
        super(context);
        this.c = w79Var;
    }
}
