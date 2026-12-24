package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class re0 extends ImageView {
    public long a;
    public final se0 b;

    public re0(se0 se0Var, Activity activity) {
        super(activity);
        this.b = se0Var;
        this.a = 0L;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cqc cqcVar;
        int action = motionEvent.getAction();
        se0 se0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            se0Var.b = true;
            se0Var.c = false;
            bm.h3(new be(se0Var, 350, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            se0Var.b = false;
            if (!se0Var.c && (cqcVar = se0Var.d) != null) {
                cqcVar.a(Boolean.FALSE);
                try {
                    se0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
