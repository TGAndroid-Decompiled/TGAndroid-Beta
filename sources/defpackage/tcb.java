package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public final class tcb extends LinearLayout {
    public final byte a;
    public final meb b;

    public tcb(meb mebVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = mebVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                if (!mebVar.c3.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
                if (!mebVar.c3.c(1)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!mebVar.c3.c(2)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (!mebVar.c3.c(3)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
