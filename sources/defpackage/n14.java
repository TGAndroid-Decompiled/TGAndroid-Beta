package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class n14 extends ImageView {
    public final x34 a;

    public n14(x34 x34Var, Context context) {
        super(context);
        this.a = x34Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        y24 y24Var;
        int action = motionEvent.getAction();
        x34 x34Var = this.a;
        if (action == 0) {
            x34Var.Q1 = true;
            x34Var.R1 = false;
            gl.e3(new lm3(x34Var, 350, (byte) 4), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            x34Var.Q1 = false;
            if (!x34Var.R1 && (y24Var = x34Var.u1) != null && y24Var.l()) {
                try {
                    x34Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
