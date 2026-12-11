package defpackage;

import android.view.View;
public final class bn4 extends ho {
    public final byte e0;
    public final Object f0;

    public bn4(Runnable runnable) {
        super(false, true, true, true, false);
        this.e0 = (byte) 1;
        this.f0 = runnable;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                ((View) obj).invalidate();
                return;
            case 1:
                ((Runnable) obj).run();
                return;
            default:
                ((ywa) obj).invalidate();
                return;
        }
    }

    public bn4(View view, byte b) {
        super(false, false, false, true, true);
        this.e0 = b;
        this.f0 = view;
    }
}
