package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class m9b extends ImageReceiver {
    public final Runnable[] K1;
    public final ow0 L1;

    public m9b(Runnable[] runnableArr, ow0 ow0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = ow0Var;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            hm.r(runnable);
            ((e5b) this.L1.d).run();
        }
        hm.c3(new mma(this, (byte) 28));
        return h0;
    }
}
