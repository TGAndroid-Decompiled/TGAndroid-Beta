package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ca4 implements pa4, no5 {
    public final la4 a;

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            la4 la4Var = this.a;
            if (la4Var.S >= 1.0f) {
                la4Var.post(new ba4(la4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z(int i, Drawable drawable) {
    }
}
