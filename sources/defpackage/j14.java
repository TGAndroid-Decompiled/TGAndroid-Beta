package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class j14 extends ImageView {
    public final t34 a;

    public j14(t34 t34Var, Context context) {
        super(context);
        this.a = t34Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u24 u24Var;
        int action = motionEvent.getAction();
        t34 t34Var = this.a;
        if (action == 0) {
            t34Var.Q1 = true;
            t34Var.R1 = false;
            hm.d3(new om3(t34Var, 350, (byte) 4), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            t34Var.Q1 = false;
            if (!t34Var.R1 && (u24Var = t34Var.u1) != null && u24Var.l()) {
                try {
                    t34Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
