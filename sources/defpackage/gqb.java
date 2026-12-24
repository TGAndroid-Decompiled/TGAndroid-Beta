package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class gqb extends ImageReceiver {
    public final Runnable[] Q1;
    public final jy0 R1;

    public gqb(Runnable[] runnableArr, jy0 jy0Var) {
        super(null);
        this.Q1 = runnableArr;
        this.R1 = jy0Var;
    }

    @Override
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean g0 = super.g0(drawable, str, i, z, i2);
        Runnable runnable = this.Q1[0];
        if (runnable != null) {
            cn.r(runnable);
            ((rpb) this.R1.d).run();
        }
        cn.g3(new adb(this, (byte) 21));
        return g0;
    }
}
