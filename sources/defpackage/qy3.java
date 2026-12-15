package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class qy3 implements vt5 {
    public final ry3 a;
    public final boolean b;
    public final xa7 c;
    public final sy3 d;

    public qy3(sy3 sy3Var, ry3 ry3Var, boolean z, xa7 xa7Var) {
        this.d = sy3Var;
        this.a = ry3Var;
        this.b = z;
        this.c = xa7Var;
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        xa7 xa7Var;
        if (this.b && (xa7Var = this.c) != null && xa7Var.H2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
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
