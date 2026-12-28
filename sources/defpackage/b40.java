package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
public final class b40 extends a7a {
    public final j40 q0;

    public b40(j40 j40Var, Activity activity, wie wieVar) {
        super(wieVar, activity, false);
        this.q0 = j40Var;
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        if (this.q0.z2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
