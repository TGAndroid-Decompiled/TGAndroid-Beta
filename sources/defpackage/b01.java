package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class b01 extends n1a {
    public final byte n0;

    public b01(Context context, tsb tsbVar) {
        super(tsbVar, context, false);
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

    public b01(Context context, boolean z, wqb wqbVar, byte b) {
        super(wqbVar, context, z);
        this.n0 = b;
    }

    public b01(Context context) {
        super(context);
        this.n0 = (byte) 1;
    }
}
