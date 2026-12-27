package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
public final class q40 extends vga {
    public final y40 q0;

    public q40(y40 y40Var, Activity activity, krd krdVar) {
        super(krdVar, activity, false);
        this.q0 = y40Var;
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        if (this.q0.z2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
