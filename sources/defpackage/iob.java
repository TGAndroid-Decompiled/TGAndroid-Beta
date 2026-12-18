package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class iob extends ImageReceiver {
    public final Runnable[] Q1;
    public final kx0 R1;

    public iob(Runnable[] runnableArr, kx0 kx0Var) {
        super(null);
        this.Q1 = runnableArr;
        this.R1 = kx0Var;
    }

    @Override
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean g0 = super.g0(drawable, str, i, z, i2);
        Runnable runnable = this.Q1[0];
        if (runnable != null) {
            cm.r(runnable);
            ((hob) this.R1.d).run();
        }
        cm.f3(new ibb(this, (byte) 18));
        return g0;
    }
}
