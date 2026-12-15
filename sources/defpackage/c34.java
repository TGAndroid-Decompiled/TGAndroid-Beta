package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class c34 extends ImageView {
    public final m54 a;

    public c34(m54 m54Var, Context context) {
        super(context);
        this.a = m54Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        n44 n44Var;
        int action = motionEvent.getAction();
        m54 m54Var = this.a;
        if (action == 0) {
            m54Var.Q1 = true;
            m54Var.R1 = false;
            bm.g3(new f33(m54Var, 350, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            m54Var.Q1 = false;
            if (!m54Var.R1 && (n44Var = m54Var.u1) != null && n44Var.l()) {
                try {
                    m54Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
