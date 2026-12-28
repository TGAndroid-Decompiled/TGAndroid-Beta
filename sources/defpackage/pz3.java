package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class pz3 implements du5 {
    public final qz3 a;
    public final boolean b;
    public final xa7 c;
    public final rz3 d;

    public pz3(rz3 rz3Var, qz3 qz3Var, boolean z, xa7 xa7Var) {
        this.d = rz3Var;
        this.a = qz3Var;
        this.b = z;
        this.c = xa7Var;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
        xa7 xa7Var;
        if (this.b && (xa7Var = this.c) != null && xa7Var.Q2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.K.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }
}
