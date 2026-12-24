package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
public final class s40 extends dha {
    public final a50 q0;

    public s40(a50 a50Var, Activity activity, h8c h8cVar) {
        super(h8cVar, activity, false);
        this.q0 = a50Var;
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        if (this.q0.z2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
