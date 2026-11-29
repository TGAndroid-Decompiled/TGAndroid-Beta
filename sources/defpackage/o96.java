package defpackage;

import java.util.WeakHashMap;
public final class o96 implements Runnable {
    public final byte a;
    public final q96 b;

    public o96(q96 q96Var, byte b) {
        this.a = b;
        this.b = q96Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q96 q96Var = this.b;
        switch (b) {
            case 0:
                dt3 dt3Var = q96Var.c;
                if (dt3Var != null) {
                    dt3Var.setListSelectionHidden(true);
                    dt3Var.requestLayout();
                    return;
                }
                return;
            default:
                dt3 dt3Var2 = q96Var.c;
                if (dt3Var2 != null) {
                    WeakHashMap weakHashMap = lkc.a;
                    if (dt3Var2.isAttachedToWindow() && q96Var.c.getCount() > q96Var.c.getChildCount() && q96Var.c.getChildCount() <= q96Var.y) {
                        q96Var.P.setInputMethodMode(2);
                        q96Var.g();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
