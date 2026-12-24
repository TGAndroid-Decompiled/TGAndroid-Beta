package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ti7 extends c8 {
    public final byte e0;

    public ti7(Context context, int i, boolean z, boolean z2, h8c h8cVar, byte b) {
        super(i, h8cVar, context, z, z2);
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
