package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class qj3 extends or4 {
    public final byte L;

    public qj3(Context context, kqb kqbVar, byte b) {
        super(context, kqbVar);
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
