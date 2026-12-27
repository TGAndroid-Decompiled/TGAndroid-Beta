package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class eh4 implements vh4, tz5 {
    public final qh4 a;

    public eh4(qh4 qh4Var) {
        this.a = qh4Var;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            qh4 qh4Var = this.a;
            if (qh4Var.h0 >= 1.0f) {
                qh4Var.post(new dh4(qh4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }
}
