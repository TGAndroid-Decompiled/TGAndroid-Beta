package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class tc4 implements jd4, xt5 {
    public final ed4 a;

    public tc4(ed4 ed4Var) {
        this.a = ed4Var;
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            ed4 ed4Var = this.a;
            if (ed4Var.d0 >= 1.0f) {
                ed4Var.post(new sc4(ed4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }
}
