package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class icb extends ImageReceiver {
    public final Runnable[] K1;
    public final mw0 L1;

    public icb(Runnable[] runnableArr, mw0 mw0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = mw0Var;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            ol.r(runnable);
            ((o2b) this.L1.d).run();
        }
        ol.d3(new eoa(this, (byte) 29));
        return h0;
    }
}
