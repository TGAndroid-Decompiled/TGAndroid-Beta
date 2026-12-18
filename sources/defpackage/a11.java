package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class a11 extends nfa {
    public final byte q0;

    public a11(Context context, g8c g8cVar) {
        super(g8cVar, context, false);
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

    public a11(Context context, boolean z, f6c f6cVar, byte b) {
        super(f6cVar, context, z);
        this.q0 = b;
    }

    public a11(Context context) {
        super(context);
        this.q0 = (byte) 1;
    }
}
