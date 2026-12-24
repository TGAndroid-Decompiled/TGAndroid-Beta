package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class a21 extends dha {
    public final byte q0;

    public a21(Context context, iac iacVar) {
        super(iacVar, context, false);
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

    public a21(Context context, boolean z, h8c h8cVar, byte b) {
        super(h8cVar, context, z);
        this.q0 = b;
    }

    public a21(Context context) {
        super(context);
        this.q0 = (byte) 1;
    }
}
