package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class uc4 implements kd4, au5 {
    public final fd4 a;

    public uc4(fd4 fd4Var) {
        this.a = fd4Var;
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            fd4 fd4Var = this.a;
            if (fd4Var.d0 >= 1.0f) {
                fd4Var.post(new tc4(fd4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }
}
