package defpackage;

import java.util.WeakHashMap;
public final class nj6 implements Runnable {
    public final byte a;
    public final pj6 b;

    public nj6(pj6 pj6Var, byte b) {
        this.a = b;
        this.b = pj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pj6 pj6Var = this.b;
        switch (b) {
            case 0:
                jx3 jx3Var = pj6Var.c;
                if (jx3Var != null) {
                    jx3Var.setListSelectionHidden(true);
                    jx3Var.requestLayout();
                    return;
                }
                return;
            default:
                jx3 jx3Var2 = pj6Var.c;
                if (jx3Var2 != null) {
                    WeakHashMap weakHashMap = c2d.a;
                    if (jx3Var2.isAttachedToWindow() && pj6Var.c.getCount() > pj6Var.c.getChildCount() && pj6Var.c.getChildCount() <= pj6Var.y) {
                        pj6Var.S.setInputMethodMode(2);
                        pj6Var.g();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
