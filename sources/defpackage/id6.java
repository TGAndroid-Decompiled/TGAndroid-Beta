package defpackage;

import java.util.WeakHashMap;
public final class id6 implements Runnable {
    public final byte a;
    public final kd6 b;

    public id6(kd6 kd6Var, byte b) {
        this.a = b;
        this.b = kd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kd6 kd6Var = this.b;
        switch (b) {
            case 0:
                eu3 eu3Var = kd6Var.c;
                if (eu3Var != null) {
                    eu3Var.setListSelectionHidden(true);
                    eu3Var.requestLayout();
                    return;
                }
                return;
            default:
                eu3 eu3Var2 = kd6Var.c;
                if (eu3Var2 != null) {
                    WeakHashMap weakHashMap = qpc.a;
                    if (eu3Var2.isAttachedToWindow() && kd6Var.c.getCount() > kd6Var.c.getChildCount() && kd6Var.c.getChildCount() <= kd6Var.y) {
                        kd6Var.P.setInputMethodMode(2);
                        kd6Var.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
