package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class cg0 extends ImageView {
    public long a;
    public final dg0 b;

    public cg0(dg0 dg0Var, Activity activity) {
        super(activity);
        this.b = dg0Var;
        this.a = 0L;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cxc cxcVar;
        int action = motionEvent.getAction();
        dg0 dg0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            dg0Var.b = true;
            dg0Var.c = false;
            cn.h3(new cf(dg0Var, 350, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            dg0Var.b = false;
            if (!dg0Var.c && (cxcVar = dg0Var.d) != null) {
                cxcVar.a(Boolean.FALSE);
                try {
                    dg0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
