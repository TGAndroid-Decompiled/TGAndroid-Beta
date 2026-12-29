package defpackage;

import java.util.WeakHashMap;
public final class pe6 implements Runnable {
    public final byte a;
    public final re6 b;

    public pe6(re6 re6Var, byte b) {
        this.a = b;
        this.b = re6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        re6 re6Var = this.b;
        switch (b) {
            case 0:
                lv3 lv3Var = re6Var.c;
                if (lv3Var != null) {
                    lv3Var.setListSelectionHidden(true);
                    lv3Var.requestLayout();
                    return;
                }
                return;
            default:
                lv3 lv3Var2 = re6Var.c;
                if (lv3Var2 != null) {
                    WeakHashMap weakHashMap = cif.a;
                    if (lv3Var2.isAttachedToWindow() && re6Var.c.getCount() > re6Var.c.getChildCount() && re6Var.c.getChildCount() <= re6Var.y) {
                        re6Var.S.setInputMethodMode(2);
                        re6Var.g();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
