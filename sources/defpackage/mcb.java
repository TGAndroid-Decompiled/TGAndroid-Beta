package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public final class mcb extends LinearLayout {
    public final byte a;
    public final geb b;

    public mcb(geb gebVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = gebVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                if (!gebVar.c3.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
                if (!gebVar.c3.c(1)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!gebVar.c3.c(2)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (!gebVar.c3.c(3)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
