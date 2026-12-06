package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class m24 extends ImageView {
    public final w44 a;

    public m24(w44 w44Var, Context context) {
        super(context);
        this.a = w44Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        x34 x34Var;
        int action = motionEvent.getAction();
        w44 w44Var = this.a;
        if (action == 0) {
            w44Var.Q1 = true;
            w44Var.R1 = false;
            ul.f3(new kn3(w44Var, 350, (byte) 5), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            w44Var.Q1 = false;
            if (!w44Var.R1 && (x34Var = w44Var.u1) != null && x34Var.l()) {
                try {
                    w44Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
