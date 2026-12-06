package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class f01 extends x5a {
    public final byte n0;

    public f01(Context context, kxb kxbVar) {
        super(kxbVar, context, false);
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

    public f01(Context context, boolean z, nvb nvbVar, byte b) {
        super(nvbVar, context, z);
        this.n0 = b;
    }

    public f01(Context context) {
        super(context);
        this.n0 = (byte) 1;
    }
}
