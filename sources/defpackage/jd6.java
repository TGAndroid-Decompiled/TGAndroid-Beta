package defpackage;

import java.util.WeakHashMap;
public final class jd6 implements Runnable {
    public final byte a;
    public final ld6 b;

    public jd6(ld6 ld6Var, byte b) {
        this.a = b;
        this.b = ld6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ld6 ld6Var = this.b;
        switch (b) {
            case 0:
                gu3 gu3Var = ld6Var.c;
                if (gu3Var != null) {
                    gu3Var.setListSelectionHidden(true);
                    gu3Var.requestLayout();
                    return;
                }
                return;
            default:
                gu3 gu3Var2 = ld6Var.c;
                if (gu3Var2 != null) {
                    WeakHashMap weakHashMap = aqc.a;
                    if (gu3Var2.isAttachedToWindow() && ld6Var.c.getCount() > ld6Var.c.getChildCount() && ld6Var.c.getChildCount() <= ld6Var.y) {
                        ld6Var.P.setInputMethodMode(2);
                        ld6Var.g();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
