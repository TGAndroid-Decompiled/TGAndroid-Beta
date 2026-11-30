package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ia4 implements va4, rp5 {
    public final ra4 a;

    public ia4(ra4 ra4Var) {
        this.a = ra4Var;
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            ra4 ra4Var = this.a;
            if (ra4Var.S >= 1.0f) {
                ra4Var.post(new ha4(ra4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
