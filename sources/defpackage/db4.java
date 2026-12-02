package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class db4 implements qb4, nq5 {
    public final mb4 a;

    public db4(mb4 mb4Var) {
        this.a = mb4Var;
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            mb4 mb4Var = this.a;
            if (mb4Var.T >= 1.0f) {
                mb4Var.post(new cb4(mb4Var, (byte) 1));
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
