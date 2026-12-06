package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class qb2 implements xr5 {
    public boolean a;
    public final d51 b;
    public final f51 c;

    public qb2(f51 f51Var, d51 d51Var) {
        this.c = f51Var;
        this.b = d51Var;
    }

    @Override
    public final void D(int i, Drawable drawable) {
        d99 d99Var;
        il0 il0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof d99;
                d51 d51Var = this.b;
                if (z && (il0Var = (d99Var = (d99) drawable).C0) != null && il0Var.h()) {
                    d99Var.B0 = new kz1(this, d51Var, (byte) 27);
                    return;
                }
                this.c.d();
                d51Var.run();
            }
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
