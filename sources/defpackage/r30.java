package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
public final class r30 extends nfa {
    public final z30 q0;

    public r30(z30 z30Var, Activity activity, f6c f6cVar) {
        super(f6cVar, activity, false);
        this.q0 = z30Var;
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        if (this.q0.z2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
