package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class i24 extends ImageView {
    public final s44 a;

    public i24(s44 s44Var, Context context) {
        super(context);
        this.a = s44Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        t34 t34Var;
        int action = motionEvent.getAction();
        s44 s44Var = this.a;
        if (action == 0) {
            s44Var.Q1 = true;
            s44Var.R1 = false;
            pl.f3(new fn3(s44Var, 350, (byte) 5), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            s44Var.Q1 = false;
            if (!s44Var.R1 && (t34Var = s44Var.u1) != null && t34Var.l()) {
                try {
                    s44Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
