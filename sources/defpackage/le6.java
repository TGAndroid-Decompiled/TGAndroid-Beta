package defpackage;

import java.util.WeakHashMap;
public final class le6 implements Runnable {
    public final byte a;
    public final ne6 b;

    public le6(ne6 ne6Var, byte b) {
        this.a = b;
        this.b = ne6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ne6 ne6Var = this.b;
        switch (b) {
            case 0:
                kv3 kv3Var = ne6Var.c;
                if (kv3Var != null) {
                    kv3Var.setListSelectionHidden(true);
                    kv3Var.requestLayout();
                    return;
                }
                return;
            default:
                kv3 kv3Var2 = ne6Var.c;
                if (kv3Var2 != null) {
                    WeakHashMap weakHashMap = fef.a;
                    if (kv3Var2.isAttachedToWindow() && ne6Var.c.getCount() > ne6Var.c.getChildCount() && ne6Var.c.getChildCount() <= ne6Var.y) {
                        ne6Var.S.setInputMethodMode(2);
                        ne6Var.g();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
