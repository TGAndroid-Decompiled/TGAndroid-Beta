package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class sd0 extends ImageView {
    public long a;
    public final td0 b;

    public sd0(td0 td0Var, Activity activity) {
        super(activity);
        this.b = td0Var;
        this.a = 0L;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        phc phcVar;
        int action = motionEvent.getAction();
        td0 td0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            td0Var.b = true;
            td0Var.c = false;
            gl.e3(new yd(td0Var, 350, (byte) 8), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            td0Var.b = false;
            if (!td0Var.c && (phcVar = td0Var.d) != null) {
                phcVar.a(Boolean.FALSE);
                try {
                    td0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
