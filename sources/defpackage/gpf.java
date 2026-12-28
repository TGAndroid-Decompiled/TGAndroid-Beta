package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class gpf extends dp3 {
    public final hpf P;

    public gpf(hpf hpfVar, Context context) {
        super(context);
        this.P = hpfVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.P.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
