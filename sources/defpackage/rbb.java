package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class rbb extends ImageReceiver {
    public final Runnable[] K1;
    public final aw0 L1;

    public rbb(Runnable[] runnableArr, aw0 aw0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = aw0Var;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            gl.r(runnable);
            ((w1b) this.L1.d).run();
        }
        gl.d3(new pbb(this, (byte) 1));
        return h0;
    }
}
