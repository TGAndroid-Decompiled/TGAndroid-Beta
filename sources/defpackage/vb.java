package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class vb extends v61 {
    public final byte p0;

    public vb(Context context, boolean z, wie wieVar, byte b) {
        super(wieVar, context, z);
        this.p0 = b;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.p0) {
            case 1:
                if (!this.h0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean j() {
        switch (this.p0) {
            case 0:
            case 3:
                return false;
            default:
                return super.j();
        }
    }
}
