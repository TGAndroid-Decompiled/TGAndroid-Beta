package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class m14 extends ImageView {
    public final w34 a;

    public m14(w34 w34Var, Context context) {
        super(context);
        this.a = w34Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        x24 x24Var;
        int action = motionEvent.getAction();
        w34 w34Var = this.a;
        if (action == 0) {
            w34Var.Q1 = true;
            w34Var.R1 = false;
            gl.e3(new lm3(w34Var, 350, (byte) 4), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            w34Var.Q1 = false;
            if (!w34Var.R1 && (x24Var = w34Var.u1) != null && x24Var.l()) {
                try {
                    w34Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
