package defpackage;

import java.util.WeakHashMap;
public final class ec6 implements Runnable {
    public final byte a;
    public final gc6 b;

    public ec6(gc6 gc6Var, byte b) {
        this.a = b;
        this.b = gc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gc6 gc6Var = this.b;
        switch (b) {
            case 0:
                cu3 cu3Var = gc6Var.c;
                if (cu3Var != null) {
                    cu3Var.setListSelectionHidden(true);
                    cu3Var.requestLayout();
                    return;
                }
                return;
            default:
                cu3 cu3Var2 = gc6Var.c;
                if (cu3Var2 != null) {
                    WeakHashMap weakHashMap = gpc.a;
                    if (cu3Var2.isAttachedToWindow() && gc6Var.c.getCount() > gc6Var.c.getChildCount() && gc6Var.c.getChildCount() <= gc6Var.y) {
                        gc6Var.P.setInputMethodMode(2);
                        gc6Var.g();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
