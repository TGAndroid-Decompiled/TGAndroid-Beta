package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class tb2 implements at5 {
    public boolean a;
    public final i51 b;
    public final k51 c;

    public tb2(k51 k51Var, i51 i51Var) {
        this.c = k51Var;
        this.b = i51Var;
    }

    @Override
    public final void y0(int i, Drawable drawable) {
        z99 z99Var;
        ol0 ol0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof z99;
                i51 i51Var = this.b;
                if (z && (ol0Var = (z99Var = (z99) drawable).C0) != null && ol0Var.h()) {
                    z99Var.B0 = new gz1(this, i51Var, (byte) 28);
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
