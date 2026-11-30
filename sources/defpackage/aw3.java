package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class aw3 implements no5 {
    public final bw3 a;
    public final boolean b;
    public final y57 c;
    public final cw3 d;

    public aw3(cw3 cw3Var, bw3 bw3Var, boolean z, y57 y57Var) {
        this.d = cw3Var;
        this.a = bw3Var;
        this.b = z;
        this.c = y57Var;
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        y57 y57Var;
        if (this.b && (y57Var = this.c) != null && y57Var.F2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().I(0, false, true);
        }
    }

    @Override
    public final void z(int i, Drawable drawable) {
    }
}
