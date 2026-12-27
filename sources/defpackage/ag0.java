package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class ag0 extends ImageView {
    public long a;
    public final bg0 b;

    public ag0(bg0 bg0Var, Activity activity) {
        super(activity);
        this.b = bg0Var;
        this.a = 0L;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qhe qheVar;
        int action = motionEvent.getAction();
        bg0 bg0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            bg0Var.b = true;
            bg0Var.c = false;
            an.i3(new bf(bg0Var, 350, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            bg0Var.b = false;
            if (!bg0Var.c && (qheVar = bg0Var.d) != null) {
                qheVar.a(Boolean.FALSE);
                try {
                    bg0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
