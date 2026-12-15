package defpackage;

import java.util.WeakHashMap;
public final class je6 implements Runnable {
    public final byte a;
    public final le6 b;

    public je6(le6 le6Var, byte b) {
        this.a = b;
        this.b = le6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        le6 le6Var = this.b;
        switch (b) {
            case 0:
                vu3 vu3Var = le6Var.c;
                if (vu3Var != null) {
                    vu3Var.setListSelectionHidden(true);
                    vu3Var.requestLayout();
                    return;
                }
                return;
            default:
                vu3 vu3Var2 = le6Var.c;
                if (vu3Var2 != null) {
                    WeakHashMap weakHashMap = vrc.a;
                    if (vu3Var2.isAttachedToWindow() && le6Var.c.getCount() > le6Var.c.getChildCount() && le6Var.c.getChildCount() <= le6Var.y) {
                        le6Var.P.setInputMethodMode(2);
                        le6Var.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
