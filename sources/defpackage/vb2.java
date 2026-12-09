package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class vb2 implements bt5 {
    public boolean a;
    public final i51 b;
    public final k51 c;

    public vb2(k51 k51Var, i51 i51Var) {
        this.c = k51Var;
        this.b = i51Var;
    }

    @Override
    public final void z0(int i, Drawable drawable) {
        ia9 ia9Var;
        nl0 nl0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof ia9;
                i51 i51Var = this.b;
                if (z && (nl0Var = (ia9Var = (ia9) drawable).C0) != null && nl0Var.h()) {
                    ia9Var.B0 = new kz1(this, i51Var, (byte) 28);
                    return;
                }
                this.c.d();
                i51Var.run();
            }
        }
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
