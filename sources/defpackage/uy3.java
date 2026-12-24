package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class uy3 implements ku5 {
    public final vy3 a;
    public final boolean b;
    public final fc7 c;
    public final wy3 d;

    public uy3(wy3 wy3Var, vy3 vy3Var, boolean z, fc7 fc7Var) {
        this.d = wy3Var;
        this.a = vy3Var;
        this.b = z;
        this.c = fc7Var;
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
        fc7 fc7Var;
        if (this.b && (fc7Var = this.c) != null && fc7Var.L2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
