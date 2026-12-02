package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ux3 implements ir5 {
    public final vx3 a;
    public final boolean b;
    public final t87 c;
    public final wx3 d;

    public ux3(wx3 wx3Var, vx3 vx3Var, boolean z, t87 t87Var) {
        this.d = wx3Var;
        this.a = vx3Var;
        this.b = z;
        this.c = t87Var;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().I(0, false, true);
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
        t87 t87Var;
        if (this.b && (t87Var = this.c) != null && t87Var.F2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }
}
