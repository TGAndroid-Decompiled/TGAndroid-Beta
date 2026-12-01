package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class nz0 extends o3a {
    public final byte n0;

    public nz0(Context context, tub tubVar) {
        super(tubVar, context, false);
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

    public nz0(Context context, boolean z, ysb ysbVar, byte b) {
        super(ysbVar, context, z);
        this.n0 = b;
    }

    public nz0(Context context) {
        super(context);
        this.n0 = (byte) 1;
    }
}
