package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class lh4 implements ci4, b06 {
    public final xh4 a;

    public lh4(xh4 xh4Var) {
        this.a = xh4Var;
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            xh4 xh4Var = this.a;
            if (xh4Var.h0 >= 1.0f) {
                xh4Var.post(new kh4(xh4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
