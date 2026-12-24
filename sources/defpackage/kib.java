package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class kib extends ImageReceiver {
    public final Runnable[] J1;
    public final sw0 K1;

    public kib(Runnable[] runnableArr, sw0 sw0Var) {
        super(null);
        this.J1 = runnableArr;
        this.K1 = sw0Var;
    }

    @Override
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean f0 = super.f0(drawable, str, i, z, i2);
        Runnable runnable = this.J1[0];
        if (runnable != null) {
            bm.r(runnable);
            ((c7b) this.K1.d).run();
        }
        bm.g3(new mcb(this, (byte) 10));
        return f0;
    }
}
