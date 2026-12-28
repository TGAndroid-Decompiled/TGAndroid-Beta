package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class qb2 implements du5 {
    public boolean a;
    public final q51 b;
    public final s51 c;

    public qb2(s51 s51Var, q51 q51Var) {
        this.c = s51Var;
        this.b = q51Var;
    }

    @Override
    public final void J(int i, Drawable drawable) {
        pa9 pa9Var;
        fm0 fm0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof pa9;
                q51 q51Var = this.b;
                if (z && (fm0Var = (pa9Var = (pa9) drawable).D0) != null && fm0Var.h()) {
                    pa9Var.C0 = new az1(this, q51Var, (byte) 28);
                    return;
                }
                this.c.d();
                q51Var.run();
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
