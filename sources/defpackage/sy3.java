package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class sy3 implements xt5 {
    public final ty3 a;
    public final boolean b;
    public final ab7 c;
    public final uy3 d;

    public sy3(uy3 uy3Var, ty3 ty3Var, boolean z, ab7 ab7Var) {
        this.d = uy3Var;
        this.a = ty3Var;
        this.b = z;
        this.c = ab7Var;
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        ab7 ab7Var;
        if (this.b && (ab7Var = this.c) != null && ab7Var.H2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().J(0, false, true);
        }
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }
}
