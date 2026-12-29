package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class rb2 implements fu5 {
    public boolean a;
    public final r51 b;
    public final t51 c;

    public rb2(t51 t51Var, r51 r51Var) {
        this.c = t51Var;
        this.b = r51Var;
    }

    @Override
    public final void J(int i, Drawable drawable) {
        ic9 ic9Var;
        fm0 fm0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof ic9;
                r51 r51Var = this.b;
                if (z && (fm0Var = (ic9Var = (ic9) drawable).D0) != null && fm0Var.h()) {
                    ic9Var.C0 = new bz1(this, r51Var, (byte) 28);
                    return;
                }
                this.c.d();
                r51Var.run();
            }
        }
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
