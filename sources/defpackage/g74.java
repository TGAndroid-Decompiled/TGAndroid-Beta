package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class g74 extends ImageView {
    public final p94 a;

    public g74(p94 p94Var, Context context) {
        super(context);
        this.a = p94Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        q84 q84Var;
        int action = motionEvent.getAction();
        p94 p94Var = this.a;
        if (action == 0) {
            p94Var.T1 = true;
            p94Var.U1 = false;
            cn.h3(new n53(p94Var, 350, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            p94Var.T1 = false;
            if (!p94Var.U1 && (q84Var = p94Var.x1) != null && q84Var.l()) {
                try {
                    p94Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
