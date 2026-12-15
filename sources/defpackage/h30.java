package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
public final class h30 extends s7a {
    public final p30 n0;

    public h30(p30 p30Var, Activity activity, yxb yxbVar) {
        super(yxbVar, activity, false);
        this.n0 = p30Var;
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
