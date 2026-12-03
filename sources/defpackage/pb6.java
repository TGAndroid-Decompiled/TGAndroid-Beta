package defpackage;

import java.util.WeakHashMap;
public final class pb6 implements Runnable {
    public final byte a;
    public final rb6 b;

    public pb6(rb6 rb6Var, byte b) {
        this.a = b;
        this.b = rb6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rb6 rb6Var = this.b;
        switch (b) {
            case 0:
                xt3 xt3Var = rb6Var.c;
                if (xt3Var != null) {
                    xt3Var.setListSelectionHidden(true);
                    xt3Var.requestLayout();
                    return;
                }
                return;
            default:
                xt3 xt3Var2 = rb6Var.c;
                if (xt3Var2 != null) {
                    WeakHashMap weakHashMap = knc.a;
                    if (xt3Var2.isAttachedToWindow() && rb6Var.c.getCount() > rb6Var.c.getChildCount() && rb6Var.c.getChildCount() <= rb6Var.y) {
                        rb6Var.P.setInputMethodMode(2);
                        rb6Var.h();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
