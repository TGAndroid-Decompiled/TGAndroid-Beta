package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public final class aza extends LinearLayout {
    public final byte a;
    public final q0b b;

    public aza(q0b q0bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = q0bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                if (!q0bVar.S2.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
                if (!q0bVar.S2.c(1)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!q0bVar.S2.c(2)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (!q0bVar.S2.c(3)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
