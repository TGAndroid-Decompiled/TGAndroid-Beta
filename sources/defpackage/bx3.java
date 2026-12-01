package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class bx3 implements nq5 {
    public final cx3 a;
    public final boolean b;
    public final z77 c;
    public final dx3 d;

    public bx3(dx3 dx3Var, cx3 cx3Var, boolean z, z77 z77Var) {
        this.d = dx3Var;
        this.a = cx3Var;
        this.b = z;
        this.c = z77Var;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        z77 z77Var;
        if (this.b && (z77Var = this.c) != null && z77Var.F2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().I(0, false, true);
        }
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }
}
