package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ty3 implements yt5 {
    public final uy3 a;
    public final boolean b;
    public final bb7 c;
    public final vy3 d;

    public ty3(vy3 vy3Var, uy3 uy3Var, boolean z, bb7 bb7Var) {
        this.d = vy3Var;
        this.a = uy3Var;
        this.b = z;
        this.c = bb7Var;
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        bb7 bb7Var;
        if (this.b && (bb7Var = this.c) != null && bb7Var.H2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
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
