package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class eb4 implements rb4, oq5 {
    public final nb4 a;

    public eb4(nb4 nb4Var) {
        this.a = nb4Var;
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            nb4 nb4Var = this.a;
            if (nb4Var.S >= 1.0f) {
                nb4Var.post(new db4(nb4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }
}
