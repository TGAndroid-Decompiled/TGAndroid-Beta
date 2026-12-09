package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ec4 implements vc4, bt5 {
    public final qc4 a;

    public ec4(qc4 qc4Var) {
        this.a = qc4Var;
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            qc4 qc4Var = this.a;
            if (qc4Var.d0 >= 1.0f) {
                qc4Var.post(new dc4(qc4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
