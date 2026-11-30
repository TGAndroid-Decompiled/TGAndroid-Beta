package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class n04 extends ImageView {
    public final x24 a;

    public n04(x24 x24Var, Context context) {
        super(context);
        this.a = x24Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        y14 y14Var;
        int action = motionEvent.getAction();
        x24 x24Var = this.a;
        if (action == 0) {
            x24Var.Q1 = true;
            x24Var.R1 = false;
            gl.e3(new rl3(x24Var, 350, (byte) 4), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            x24Var.Q1 = false;
            if (!x24Var.R1 && (y14Var = x24Var.u1) != null && y14Var.l()) {
                try {
                    x24Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
