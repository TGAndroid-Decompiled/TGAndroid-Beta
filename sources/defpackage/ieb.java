package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ieb extends ImageReceiver {
    public final Runnable[] K1;
    public final sw0 L1;

    public ieb(Runnable[] runnableArr, sw0 sw0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = sw0Var;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            ul.r(runnable);
            ((geb) this.L1.d).run();
        }
        ul.e3(new rcb(this, (byte) 5));
        return h0;
    }
}
