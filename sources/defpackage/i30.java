package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
public final class i30 extends r6a {
    public final q30 n0;

    public i30(q30 q30Var, Activity activity, iwb iwbVar) {
        super(iwbVar, activity, false);
        this.n0 = q30Var;
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
