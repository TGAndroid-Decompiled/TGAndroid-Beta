package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class e74 extends ImageView {
    public final n94 a;

    public e74(n94 n94Var, Context context) {
        super(context);
        this.a = n94Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o84 o84Var;
        int action = motionEvent.getAction();
        n94 n94Var = this.a;
        if (action == 0) {
            n94Var.T1 = true;
            n94Var.U1 = false;
            cn.h3(new l53(n94Var, 350, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            n94Var.T1 = false;
            if (!n94Var.U1 && (o84Var = n94Var.x1) != null && o84Var.l()) {
                try {
                    n94Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
