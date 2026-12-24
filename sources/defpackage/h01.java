package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class h01 extends q9a {
    public final byte n0;

    public h01(Context context, l2c l2cVar) {
        super(l2cVar, context, false);
        this.n0 = (byte) 3;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.n0) {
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

    public h01(Context context, boolean z, k0c k0cVar, byte b) {
        super(k0cVar, context, z);
        this.n0 = b;
    }

    public h01(Context context) {
        super(context);
        this.n0 = (byte) 1;
    }
}
