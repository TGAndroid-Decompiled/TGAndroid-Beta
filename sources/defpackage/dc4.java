package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class dc4 implements tc4, at5 {
    public final oc4 a;

    public dc4(oc4 oc4Var) {
        this.a = oc4Var;
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            oc4 oc4Var = this.a;
            if (oc4Var.d0 >= 1.0f) {
                oc4Var.post(new cc4(oc4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }
}
