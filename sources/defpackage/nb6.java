package defpackage;

import java.util.WeakHashMap;
public final class nb6 implements Runnable {
    public final byte a;
    public final pb6 b;

    public nb6(pb6 pb6Var, byte b) {
        this.a = b;
        this.b = pb6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pb6 pb6Var = this.b;
        switch (b) {
            case 0:
                wt3 wt3Var = pb6Var.c;
                if (wt3Var != null) {
                    wt3Var.setListSelectionHidden(true);
                    wt3Var.requestLayout();
                    return;
                }
                return;
            default:
                wt3 wt3Var2 = pb6Var.c;
                if (wt3Var2 != null) {
                    WeakHashMap weakHashMap = jnc.a;
                    if (wt3Var2.isAttachedToWindow() && pb6Var.c.getCount() > pb6Var.c.getChildCount() && pb6Var.c.getChildCount() <= pb6Var.y) {
                        pb6Var.P.setInputMethodMode(2);
                        pb6Var.h();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
