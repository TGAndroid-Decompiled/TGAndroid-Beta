package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class cz0 extends f1a {
    public final byte n0;

    public cz0(Context context, gsb gsbVar) {
        super(gsbVar, context, false);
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

    public cz0(Context context, boolean z, kqb kqbVar, byte b) {
        super(kqbVar, context, z);
        this.n0 = b;
    }

    public cz0(Context context) {
        super(context);
        this.n0 = (byte) 1;
    }
}
