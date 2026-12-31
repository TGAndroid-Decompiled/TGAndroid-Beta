package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class bf0 extends ImageView {
    public long a;
    public final cf0 b;

    public bf0(cf0 cf0Var, Activity activity) {
        super(activity);
        this.b = cf0Var;
        this.a = 0L;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yjf yjfVar;
        int action = motionEvent.getAction();
        cf0 cf0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            cf0Var.b = true;
            cf0Var.c = false;
            pm.i3(new ze(cf0Var, 350, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            cf0Var.b = false;
            if (!cf0Var.c && (yjfVar = cf0Var.d) != null) {
                yjfVar.a(Boolean.FALSE);
                try {
                    cf0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
