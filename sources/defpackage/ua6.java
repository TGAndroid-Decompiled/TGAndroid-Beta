package defpackage;

import java.util.WeakHashMap;
public final class ua6 implements Runnable {
    public final byte a;
    public final wa6 b;

    public ua6(wa6 wa6Var, byte b) {
        this.a = b;
        this.b = wa6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wa6 wa6Var = this.b;
        switch (b) {
            case 0:
                dt3 dt3Var = wa6Var.c;
                if (dt3Var != null) {
                    dt3Var.setListSelectionHidden(true);
                    dt3Var.requestLayout();
                    return;
                }
                return;
            default:
                dt3 dt3Var2 = wa6Var.c;
                if (dt3Var2 != null) {
                    WeakHashMap weakHashMap = lmc.a;
                    if (dt3Var2.isAttachedToWindow() && wa6Var.c.getCount() > wa6Var.c.getChildCount() && wa6Var.c.getChildCount() <= wa6Var.y) {
                        wa6Var.P.setInputMethodMode(2);
                        wa6Var.h();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
