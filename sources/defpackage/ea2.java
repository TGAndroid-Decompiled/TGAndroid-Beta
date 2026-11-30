package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ea2 implements rp5 {
    public boolean a;
    public final a41 b;
    public final c41 c;

    public ea2(c41 c41Var, a41 a41Var) {
        this.c = c41Var;
        this.b = a41Var;
    }

    @Override
    public final void G(int i, Drawable drawable) {
        p59 p59Var;
        ek0 ek0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof p59;
                a41 a41Var = this.b;
                if (z && (ek0Var = (p59Var = (p59) drawable).C0) != null && ek0Var.g()) {
                    p59Var.B0 = new gy1(this, a41Var, (byte) 28);
                    return;
                }
                this.c.d();
                a41Var.run();
            }
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
