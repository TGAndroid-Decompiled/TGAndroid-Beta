package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class o24 extends ImageView {
    public final y44 a;

    public o24(y44 y44Var, Context context) {
        super(context);
        this.a = y44Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        z34 z34Var;
        int action = motionEvent.getAction();
        y44 y44Var = this.a;
        if (action == 0) {
            y44Var.Q1 = true;
            y44Var.R1 = false;
            am.g3(new t23(y44Var, 350, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            y44Var.Q1 = false;
            if (!y44Var.R1 && (z34Var = y44Var.u1) != null && z34Var.l()) {
                try {
                    y44Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
