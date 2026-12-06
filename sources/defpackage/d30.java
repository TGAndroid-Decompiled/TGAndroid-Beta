package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
public final class d30 extends x5a {
    public final l30 n0;

    public d30(l30 l30Var, Activity activity, nvb nvbVar) {
        super(nvbVar, activity, false);
        this.n0 = l30Var;
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
