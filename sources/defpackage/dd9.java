package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class dd9 extends ImageReceiver {
    public final fd9 J1;

    public dd9(fd9 fd9Var) {
        super(null);
        this.J1 = fd9Var;
    }

    @Override
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.J1.c();
        }
        return super.f0(drawable, str, i, z, i2);
    }
}
