package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class a74 extends ImageView {
    public final j94 a;

    public a74(j94 j94Var, Context context) {
        super(context);
        this.a = j94Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k84 k84Var;
        int action = motionEvent.getAction();
        j94 j94Var = this.a;
        if (action == 0) {
            j94Var.T1 = true;
            j94Var.U1 = false;
            an.i3(new f53(j94Var, 350, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            j94Var.T1 = false;
            if (!j94Var.U1 && (k84Var = j94Var.x1) != null && k84Var.l()) {
                try {
                    j94Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
