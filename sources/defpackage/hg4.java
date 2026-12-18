package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class hg4 implements yg4, uy5 {
    public final tg4 a;

    public hg4(tg4 tg4Var) {
        this.a = tg4Var;
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            tg4 tg4Var = this.a;
            if (tg4Var.g0 >= 1.0f) {
                tg4Var.post(new gg4(tg4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override
    public final void E(int i, Drawable drawable) {
    }
}
