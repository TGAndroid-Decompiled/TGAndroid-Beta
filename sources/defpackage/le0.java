package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class le0 extends ImageView {
    public long a;
    public final me0 b;

    public le0(me0 me0Var, Activity activity) {
        super(activity);
        this.b = me0Var;
        this.a = 0L;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mkc mkcVar;
        int action = motionEvent.getAction();
        me0 me0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            me0Var.b = true;
            me0Var.c = false;
            ul.f3(new ne(me0Var, 350, (byte) 8), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            me0Var.b = false;
            if (!me0Var.c && (mkcVar = me0Var.d) != null) {
                mkcVar.a(Boolean.FALSE);
                try {
                    me0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
