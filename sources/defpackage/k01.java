package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class k01 extends l6a {
    public final byte n0;

    public k01(Context context, ayb aybVar) {
        super(aybVar, context, false);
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

    public k01(Context context, boolean z, ewb ewbVar, byte b) {
        super(ewbVar, context, z);
        this.n0 = b;
    }

    public k01(Context context) {
        super(context);
        this.n0 = (byte) 1;
    }
}
