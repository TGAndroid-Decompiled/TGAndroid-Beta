package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class h24 extends ImageView {
    public final r44 a;

    public h24(r44 r44Var, Context context) {
        super(context);
        this.a = r44Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s34 s34Var;
        int action = motionEvent.getAction();
        r44 r44Var = this.a;
        if (action == 0) {
            r44Var.Q1 = true;
            r44Var.R1 = false;
            ol.e3(new en3(r44Var, 350, (byte) 5), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            r44Var.Q1 = false;
            if (!r44Var.R1 && (s34Var = r44Var.u1) != null && s34Var.l()) {
                try {
                    r44Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
