package defpackage;

import android.view.View;
public final class tl4 extends gn {
    public final byte e0 = 0;
    public final Object f0;

    public tl4(View view) {
        super(false, false, false, false, true);
        this.f0 = view;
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
                ((tta) obj).invalidate();
                return;
        }
    }

    public tl4(Runnable runnable) {
        super(false, true, true, true, false);
        this.f0 = runnable;
    }

    public tl4(tta ttaVar) {
        super(false, false, false, true, true);
        this.f0 = ttaVar;
    }
}
