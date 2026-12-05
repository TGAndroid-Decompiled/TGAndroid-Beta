package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class lb2 implements qr5 {
    public boolean a;
    public final y41 b;
    public final a51 c;

    public lb2(a51 a51Var, y41 y41Var) {
        this.c = a51Var;
        this.b = y41Var;
    }

    @Override
    public final void z0(int i, Drawable drawable) {
        u89 u89Var;
        cl0 cl0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof u89;
                y41 y41Var = this.b;
                if (z && (cl0Var = (u89Var = (u89) drawable).C0) != null && cl0Var.h()) {
                    u89Var.B0 = new fz1(this, y41Var, (byte) 27);
                    return;
                }
                this.c.d();
                y41Var.run();
            }
        }
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
