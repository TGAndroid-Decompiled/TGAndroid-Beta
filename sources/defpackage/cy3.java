package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class cy3 implements at5 {
    public final dy3 a;
    public final boolean b;
    public final ca7 c;
    public final ey3 d;

    public cy3(ey3 ey3Var, dy3 dy3Var, boolean z, ca7 ca7Var) {
        this.d = ey3Var;
        this.a = dy3Var;
        this.b = z;
        this.c = ca7Var;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
        ca7 ca7Var;
        if (this.b && (ca7Var = this.c) != null && ca7Var.G2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().J(0, false, true);
        }
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }
}
