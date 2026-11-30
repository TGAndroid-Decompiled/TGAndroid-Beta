package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class lab extends ImageReceiver {
    public final Runnable[] K1;
    public final pv0 L1;

    public lab(Runnable[] runnableArr, pv0 pv0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = pv0Var;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            hl.r(runnable);
            ((u0b) this.L1.d).run();
        }
        hl.d3(new lqa(this, (byte) 27));
        return h0;
    }
}
