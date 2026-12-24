package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class e34 extends ImageView {
    public final n54 a;

    public e34(n54 n54Var, Context context) {
        super(context);
        this.a = n54Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o44 o44Var;
        int action = motionEvent.getAction();
        n54 n54Var = this.a;
        if (action == 0) {
            n54Var.Q1 = true;
            n54Var.R1 = false;
            bm.h3(new d33(n54Var, 350, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            n54Var.Q1 = false;
            if (!n54Var.R1 && (o44Var = n54Var.u1) != null && o44Var.l()) {
                try {
                    n54Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
