package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class td2 implements tz5 {
    public boolean a;
    public final t61 b;
    public final v61 c;

    public td2(v61 v61Var, t61 t61Var) {
        this.c = v61Var;
        this.b = t61Var;
    }

    @Override
    public final void N(int i, Drawable drawable) {
        qj9 qj9Var;
        bn0 bn0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof qj9;
                t61 t61Var = this.b;
                if (z && (bn0Var = (qj9Var = (qj9) drawable).D0) != null && bn0Var.h()) {
                    qj9Var.C0 = new v02(this, t61Var, (byte) 28);
                    return;
                }
                this.c.d();
                t61Var.run();
            }
        }
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
