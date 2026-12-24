package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class nfd extends ks3 {
    public final ofd P;

    public nfd(ofd ofdVar, Context context) {
        super(context);
        this.P = ofdVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.P.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
