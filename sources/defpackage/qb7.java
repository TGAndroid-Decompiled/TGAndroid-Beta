package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class qb7 extends c8 {
    public final byte b0;

    public qb7(Context context, int i, boolean z, boolean z2, ayb aybVar, byte b) {
        super(i, aybVar, context, z, z2);
        this.b0 = b;
    }

    @Override
    public final void m() {
        switch (this.b0) {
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
        switch (this.b0) {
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
