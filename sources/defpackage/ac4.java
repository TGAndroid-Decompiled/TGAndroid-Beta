package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ac4 implements rc4, xr5 {
    public final mc4 a;

    public ac4(mc4 mc4Var) {
        this.a = mc4Var;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            mc4 mc4Var = this.a;
            if (mc4Var.d0 >= 1.0f) {
                mc4Var.post(new zb4(mc4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }
}
