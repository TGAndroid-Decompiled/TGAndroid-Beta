package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
public final class k20 extends l3a {
    public final s20 n0;

    public k20(s20 s20Var, Activity activity, vsb vsbVar) {
        super(vsbVar, activity, false);
        this.n0 = s20Var;
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
