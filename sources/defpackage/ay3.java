package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ay3 implements xr5 {
    public final by3 a;
    public final boolean b;
    public final k97 c;
    public final cy3 d;

    public ay3(cy3 cy3Var, by3 by3Var, boolean z, k97 k97Var) {
        this.d = cy3Var;
        this.a = by3Var;
        this.b = z;
        this.c = k97Var;
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        k97 k97Var;
        if (this.b && (k97Var = this.c) != null && k97Var.G2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().J(0, false, true);
        }
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }
}
