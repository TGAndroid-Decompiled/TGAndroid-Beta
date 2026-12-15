package defpackage;

import java.util.WeakHashMap;
public final class he6 implements Runnable {
    public final byte a;
    public final je6 b;

    public he6(je6 je6Var, byte b) {
        this.a = b;
        this.b = je6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        je6 je6Var = this.b;
        switch (b) {
            case 0:
                vu3 vu3Var = je6Var.c;
                if (vu3Var != null) {
                    vu3Var.setListSelectionHidden(true);
                    vu3Var.requestLayout();
                    return;
                }
                return;
            default:
                vu3 vu3Var2 = je6Var.c;
                if (vu3Var2 != null) {
                    WeakHashMap weakHashMap = trc.a;
                    if (vu3Var2.isAttachedToWindow() && je6Var.c.getCount() > je6Var.c.getChildCount() && je6Var.c.getChildCount() <= je6Var.y) {
                        je6Var.P.setInputMethodMode(2);
                        je6Var.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
