package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class pbb extends ImageReceiver {
    public final Runnable[] K1;
    public final aw0 L1;

    public pbb(Runnable[] runnableArr, aw0 aw0Var) {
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
            ((y1b) this.L1.d).run();
        }
        gl.d3(new hoa(this, (byte) 29));
        return h0;
    }
}
