package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class q04 extends ImageView {
    public final a34 a;

    public q04(a34 a34Var, Context context) {
        super(context);
        this.a = a34Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b24 b24Var;
        int action = motionEvent.getAction();
        a34 a34Var = this.a;
        if (action == 0) {
            a34Var.Q1 = true;
            a34Var.R1 = false;
            hl.e3(new tl3(a34Var, 350, (byte) 4), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            a34Var.Q1 = false;
            if (!a34Var.R1 && (b24Var = a34Var.u1) != null && b24Var.l()) {
                try {
                    a34Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
