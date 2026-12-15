package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class k01 extends s7a {
    public final byte n0;

    public k01(Context context, yzb yzbVar) {
        super(yzbVar, context, false);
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

    public k01(Context context, boolean z, yxb yxbVar, byte b) {
        super(yxbVar, context, z);
        this.n0 = b;
    }

    public k01(Context context) {
        super(context);
        this.n0 = (byte) 1;
    }
}
