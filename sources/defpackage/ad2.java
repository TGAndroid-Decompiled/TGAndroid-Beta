package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ad2 implements uy5 {
    public boolean a;
    public final z51 b;
    public final b61 c;

    public ad2(b61 b61Var, z51 z51Var) {
        this.c = b61Var;
        this.b = z51Var;
    }

    @Override
    public final void E(int i, Drawable drawable) {
        bi9 bi9Var;
        em0 em0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof bi9;
                z51 z51Var = this.b;
                if (z && (em0Var = (bi9Var = (bi9) drawable).D0) != null && em0Var.h()) {
                    bi9Var.C0 = new e02(this, z51Var, (byte) 27);
                    return;
                }
                this.c.d();
                z51Var.run();
            }
        }
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
