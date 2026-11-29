package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class nk3 extends tr4 {
    public final byte L;

    public nk3(Context context, wqb wqbVar, byte b) {
        super(context, wqbVar);
        this.L = b;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.L) {
            case 0:
                if (motionEvent.getAction() == 0 && getAlpha() < 0.25f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (motionEvent.getAction() == 0 && getAlpha() < 0.25f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
