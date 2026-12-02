package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class lb2 implements ir5 {
    public boolean a;
    public final x41 b;
    public final z41 c;

    public lb2(z41 z41Var, x41 x41Var) {
        this.c = z41Var;
        this.b = x41Var;
    }

    @Override
    public final void H(int i, Drawable drawable) {
        l79 l79Var;
        bl0 bl0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof l79;
                x41 x41Var = this.b;
                if (z && (bl0Var = (l79Var = (l79) drawable).C0) != null && bl0Var.g()) {
                    l79Var.B0 = new fz1(this, x41Var, (byte) 27);
                    return;
                }
                this.c.d();
                x41Var.run();
            }
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
