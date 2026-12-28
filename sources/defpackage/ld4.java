package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ld4 implements ce4, du5 {
    public final xd4 a;

    public ld4(xd4 xd4Var) {
        this.a = xd4Var;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            xd4 xd4Var = this.a;
            if (xd4Var.h0 >= 1.0f) {
                xd4Var.post(new kd4(xd4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }
}
