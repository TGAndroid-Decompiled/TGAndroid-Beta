package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class uye extends es3 {
    public final vye P;

    public uye(vye vyeVar, Context context) {
        super(context);
        this.P = vyeVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.P.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
