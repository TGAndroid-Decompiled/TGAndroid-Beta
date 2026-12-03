package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class mb2 implements jr5 {
    public boolean a;
    public final y41 b;
    public final a51 c;

    public mb2(a51 a51Var, y41 y41Var) {
        this.c = a51Var;
        this.b = y41Var;
    }

    @Override
    public final void H(int i, Drawable drawable) {
        l79 l79Var;
        cl0 cl0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof l79;
                y41 y41Var = this.b;
                if (z && (cl0Var = (l79Var = (l79) drawable).C0) != null && cl0Var.h()) {
                    l79Var.B0 = new gz1(this, y41Var, (byte) 27);
                    return;
                }
                this.c.d();
                y41Var.run();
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
