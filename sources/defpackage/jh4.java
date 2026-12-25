package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class jh4 implements ai4, xz5 {
    public final vh4 a;

    public jh4(vh4 vh4Var) {
        this.a = vh4Var;
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            vh4 vh4Var = this.a;
            if (vh4Var.h0 >= 1.0f) {
                vh4Var.post(new ih4(vh4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
