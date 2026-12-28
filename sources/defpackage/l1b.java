package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public final class l1b extends LinearLayout {
    public final byte a;
    public final c3b b;

    public l1b(c3b c3bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = c3bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                if (!c3bVar.c3.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
                if (!c3bVar.c3.c(1)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!c3bVar.c3.c(2)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (!c3bVar.c3.c(3)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
