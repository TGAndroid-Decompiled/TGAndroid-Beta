package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class lb4 implements cc4, xq5 {
    public final xb4 a;

    public lb4(xb4 xb4Var) {
        this.a = xb4Var;
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            xb4 xb4Var = this.a;
            if (xb4Var.h0 >= 1.0f) {
                xb4Var.post(new kb4(xb4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }
}
