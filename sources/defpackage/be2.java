package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class be2 implements b06 {
    public boolean a;
    public final z61 b;
    public final b71 c;

    public be2(b71 b71Var, z61 z61Var) {
        this.c = b71Var;
        this.b = z61Var;
    }

    @Override
    public final void A(int i, Drawable drawable) {
        vj9 vj9Var;
        fn0 fn0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof vj9;
                z61 z61Var = this.b;
                if (z && (fn0Var = (vj9Var = (vj9) drawable).D0) != null && fn0Var.h()) {
                    vj9Var.C0 = new c12(this, z61Var, (byte) 28);
                    return;
                }
                this.c.d();
                z61Var.run();
            }
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
