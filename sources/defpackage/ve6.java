package defpackage;

import java.util.WeakHashMap;
public final class ve6 implements Runnable {
    public final byte a;
    public final xe6 b;

    public ve6(xe6 xe6Var, byte b) {
        this.a = b;
        this.b = xe6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xe6 xe6Var = this.b;
        switch (b) {
            case 0:
                wu3 wu3Var = xe6Var.c;
                if (wu3Var != null) {
                    wu3Var.setListSelectionHidden(true);
                    wu3Var.requestLayout();
                    return;
                }
                return;
            default:
                wu3 wu3Var2 = xe6Var.c;
                if (wu3Var2 != null) {
                    WeakHashMap weakHashMap = cvc.a;
                    if (wu3Var2.isAttachedToWindow() && xe6Var.c.getCount() > xe6Var.c.getChildCount() && xe6Var.c.getChildCount() <= xe6Var.y) {
                        xe6Var.P.setInputMethodMode(2);
                        xe6Var.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
