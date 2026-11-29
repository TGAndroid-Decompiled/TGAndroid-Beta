package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ab2 implements jp5 {
    public boolean a;
    public final z41 b;
    public final b51 c;

    public ab2(b51 b51Var, z41 z41Var) {
        this.c = b51Var;
        this.b = z41Var;
    }

    @Override
    public final void G(int i, Drawable drawable) {
        q49 q49Var;
        el0 el0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof q49;
                z41 z41Var = this.b;
                if (z && (el0Var = (q49Var = (q49) drawable).C0) != null && el0Var.g()) {
                    q49Var.B0 = new zy1(this, z41Var, (byte) 29);
                    return;
                }
                this.c.d();
                z41Var.run();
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
