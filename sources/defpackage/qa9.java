package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class qa9 extends ImageReceiver {
    public final sa9 Q1;

    public qa9(sa9 sa9Var) {
        super(null);
        this.Q1 = sa9Var;
    }

    @Override
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.Q1.c();
        }
        return super.f0(drawable, str, i, z, i2);
    }
}
