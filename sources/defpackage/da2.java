package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class da2 implements no5 {
    public boolean a;
    public final a41 b;
    public final c41 c;

    public da2(c41 c41Var, a41 a41Var) {
        this.c = c41Var;
        this.b = a41Var;
    }

    @Override
    public final void z(int i, Drawable drawable) {
        j49 j49Var;
        ek0 ek0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof j49;
                a41 a41Var = this.b;
                if (z && (ek0Var = (j49Var = (j49) drawable).C0) != null && ek0Var.g()) {
                    j49Var.B0 = new gy1(this, a41Var, (byte) 28);
                    return;
                }
                this.c.d();
                a41Var.run();
            }
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
