package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public final class n0b extends LinearLayout {
    public final byte a;
    public final d2b b;

    public n0b(d2b d2bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = d2bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                if (!d2bVar.S2.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
                if (!d2bVar.S2.c(1)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!d2bVar.S2.c(2)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (!d2bVar.S2.c(3)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
