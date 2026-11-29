package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public final class bwa extends LinearLayout {
    public final byte a;
    public final sxa b;

    public bwa(sxa sxaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = sxaVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                if (!sxaVar.W2.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
                if (!sxaVar.W2.c(1)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!sxaVar.W2.c(2)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (!sxaVar.W2.c(3)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
