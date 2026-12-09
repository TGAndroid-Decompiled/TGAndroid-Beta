package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class dfb extends ImageReceiver {
    public final Runnable[] K1;
    public final xw0 L1;

    public dfb(Runnable[] runnableArr, xw0 xw0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = xw0Var;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            bm.r(runnable);
            ((xdb) this.L1.d).run();
        }
        bm.f3(new n7b(this, (byte) 11));
        return h0;
    }
}
