package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class qc7 extends a8 {
    public final byte e0;

    public qc7(Context context, int i, boolean z, boolean z2, ule uleVar, byte b) {
        super(i, uleVar, context, z, z2);
        this.e0 = b;
    }

    @Override
    public final void m() {
        switch (this.e0) {
            case 0:
                setBackground(null);
                return;
            default:
                setBackground(null);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.e0) {
            case 0:
                if (getVisibility() == 0 && getAlpha() >= 0.5f) {
                    return super.onTouchEvent(motionEvent);
                }
                return false;
            default:
                if (getVisibility() == 0 && getAlpha() >= 0.5f) {
                    return super.onTouchEvent(motionEvent);
                }
                return false;
        }
    }
}
