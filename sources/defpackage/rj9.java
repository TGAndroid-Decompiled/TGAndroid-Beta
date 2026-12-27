package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class rj9 extends ImageReceiver {
    public final tj9 Q1;

    public rj9(tj9 tj9Var) {
        super(null);
        this.Q1 = tj9Var;
    }

    @Override
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.Q1.c();
        }
        return super.g0(drawable, str, i, z, i2);
    }
}
