package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class q24 extends ImageView {
    public final a54 a;

    public q24(a54 a54Var, Context context) {
        super(context);
        this.a = a54Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b44 b44Var;
        int action = motionEvent.getAction();
        a54 a54Var = this.a;
        if (action == 0) {
            a54Var.Q1 = true;
            a54Var.R1 = false;
            bm.g3(new v23(a54Var, 350, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            a54Var.Q1 = false;
            if (!a54Var.R1 && (b44Var = a54Var.u1) != null && b44Var.l()) {
                try {
                    a54Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
