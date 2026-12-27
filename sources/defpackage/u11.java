package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class u11 extends vga {
    public final byte q0;

    public u11(Context context, ktd ktdVar) {
        super(ktdVar, context, false);
        this.q0 = (byte) 3;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.q0) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return d(motionEvent);
            case 1:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return d(motionEvent);
            case 2:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return d(motionEvent);
            default:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return d(motionEvent);
        }
    }

    public u11(Context context, boolean z, krd krdVar, byte b) {
        super(krdVar, context, z);
        this.q0 = b;
    }

    public u11(Context context) {
        super(context);
        this.q0 = (byte) 1;
    }
}
