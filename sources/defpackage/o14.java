package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class o14 implements uy5 {
    public final p14 a;
    public final boolean b;
    public final ug7 c;
    public final q14 d;

    public o14(q14 q14Var, p14 p14Var, boolean z, ug7 ug7Var) {
        this.d = q14Var;
        this.a = p14Var;
        this.b = z;
        this.c = ug7Var;
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
        ug7 ug7Var;
        if (this.b && (ug7Var = this.c) != null && ug7Var.K2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.K.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override
    public final void E(int i, Drawable drawable) {
    }
}
