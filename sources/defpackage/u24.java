package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class u24 implements xz5 {
    public final v24 a;
    public final boolean b;
    public final qh7 c;
    public final w24 d;

    public u24(w24 w24Var, v24 v24Var, boolean z, qh7 qh7Var) {
        this.d = w24Var;
        this.a = v24Var;
        this.b = z;
        this.c = qh7Var;
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        qh7 qh7Var;
        if (this.b && (qh7Var = this.c) != null && qh7Var.P2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.K.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
