package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public final class gya extends LinearLayout {
    public final byte a;
    public final wza b;

    public gya(wza wzaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wzaVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                if (!wzaVar.S2.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
                if (!wzaVar.S2.c(1)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!wzaVar.S2.c(2)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (!wzaVar.S2.c(3)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
