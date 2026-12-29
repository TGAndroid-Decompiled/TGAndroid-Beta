package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class md4 implements de4, fu5 {
    public final yd4 a;

    public md4(yd4 yd4Var) {
        this.a = yd4Var;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            yd4 yd4Var = this.a;
            if (yd4Var.h0 >= 1.0f) {
                yd4Var.post(new ld4(yd4Var, (byte) 1));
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
