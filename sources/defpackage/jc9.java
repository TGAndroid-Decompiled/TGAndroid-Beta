package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class jc9 extends ImageReceiver {
    public final lc9 Q1;

    public jc9(lc9 lc9Var) {
        super(null);
        this.Q1 = lc9Var;
    }

    @Override
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.Q1.c();
        }
        return super.f0(drawable, str, i, z, i2);
    }
}
