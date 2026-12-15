package defpackage;

import java.util.WeakHashMap;
public final class ee6 implements Runnable {
    public final byte a;
    public final ge6 b;

    public ee6(ge6 ge6Var, byte b) {
        this.a = b;
        this.b = ge6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ge6 ge6Var = this.b;
        switch (b) {
            case 0:
                su3 su3Var = ge6Var.c;
                if (su3Var != null) {
                    su3Var.setListSelectionHidden(true);
                    su3Var.requestLayout();
                    return;
                }
                return;
            default:
                su3 su3Var2 = ge6Var.c;
                if (su3Var2 != null) {
                    WeakHashMap weakHashMap = jrc.a;
                    if (su3Var2.isAttachedToWindow() && ge6Var.c.getCount() > ge6Var.c.getChildCount() && ge6Var.c.getChildCount() <= ge6Var.y) {
                        ge6Var.P.setInputMethodMode(2);
                        ge6Var.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
