package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public final class r1b extends LinearLayout {
    public final byte a;
    public final h3b b;

    public r1b(h3b h3bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = h3bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                if (!h3bVar.T2.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
                if (!h3bVar.T2.c(1)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!h3bVar.T2.c(2)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (!h3bVar.T2.c(3)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
