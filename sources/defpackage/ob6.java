package defpackage;

import java.util.WeakHashMap;
public final class ob6 implements Runnable {
    public final byte a;
    public final qb6 b;

    public ob6(qb6 qb6Var, byte b) {
        this.a = b;
        this.b = qb6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qb6 qb6Var = this.b;
        switch (b) {
            case 0:
                wt3 wt3Var = qb6Var.c;
                if (wt3Var != null) {
                    wt3Var.setListSelectionHidden(true);
                    wt3Var.requestLayout();
                    return;
                }
                return;
            default:
                wt3 wt3Var2 = qb6Var.c;
                if (wt3Var2 != null) {
                    WeakHashMap weakHashMap = knc.a;
                    if (wt3Var2.isAttachedToWindow() && qb6Var.c.getCount() > qb6Var.c.getChildCount() && qb6Var.c.getChildCount() <= qb6Var.y) {
                        qb6Var.P.setInputMethodMode(2);
                        qb6Var.h();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
