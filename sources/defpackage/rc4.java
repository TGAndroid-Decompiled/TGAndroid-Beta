package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class rc4 implements hd4, ku5 {
    public final cd4 a;

    public rc4(cd4 cd4Var) {
        this.a = cd4Var;
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            cd4 cd4Var = this.a;
            if (cd4Var.e0 >= 1.0f) {
                cd4Var.post(new qc4(cd4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
