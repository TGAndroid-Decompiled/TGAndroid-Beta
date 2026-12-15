package defpackage;

import java.util.WeakHashMap;
public final class ge6 implements Runnable {
    public final byte a;
    public final ie6 b;

    public ge6(ie6 ie6Var, byte b) {
        this.a = b;
        this.b = ie6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ie6 ie6Var = this.b;
        switch (b) {
            case 0:
                uu3 uu3Var = ie6Var.c;
                if (uu3Var != null) {
                    uu3Var.setListSelectionHidden(true);
                    uu3Var.requestLayout();
                    return;
                }
                return;
            default:
                uu3 uu3Var2 = ie6Var.c;
                if (uu3Var2 != null) {
                    WeakHashMap weakHashMap = rrc.a;
                    if (uu3Var2.isAttachedToWindow() && ie6Var.c.getCount() > ie6Var.c.getChildCount() && ie6Var.c.getChildCount() <= ie6Var.y) {
                        ie6Var.P.setInputMethodMode(2);
                        ie6Var.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
