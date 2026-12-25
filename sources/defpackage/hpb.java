package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class hpb extends ImageReceiver {
    public final Runnable[] Q1;
    public final iy0 R1;

    public hpb(Runnable[] runnableArr, iy0 iy0Var) {
        super(null);
        this.Q1 = runnableArr;
        this.R1 = iy0Var;
    }

    @Override
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean g0 = super.g0(drawable, str, i, z, i2);
        Runnable runnable = this.Q1[0];
        if (runnable != null) {
            cn.r(runnable);
            ((epb) this.R1.d).run();
        }
        cn.g3(new gab(this, (byte) 23));
        return g0;
    }
}
