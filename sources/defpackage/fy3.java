package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class fy3 implements bt5 {
    public final gy3 a;
    public final boolean b;
    public final pa7 c;
    public final hy3 d;

    public fy3(hy3 hy3Var, gy3 gy3Var, boolean z, pa7 pa7Var) {
        this.d = hy3Var;
        this.a = gy3Var;
        this.b = z;
        this.c = pa7Var;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
        pa7 pa7Var;
        if (this.b && (pa7Var = this.c) != null && pa7Var.G2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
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
    public final void z0(int i, Drawable drawable) {
    }
}
