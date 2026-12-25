package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public final class vbb extends LinearLayout {
    public final byte a;
    public final ndb b;

    public vbb(ndb ndbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ndbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                if (!ndbVar.c3.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
                if (!ndbVar.c3.c(1)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!ndbVar.c3.c(2)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (!ndbVar.c3.c(3)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
