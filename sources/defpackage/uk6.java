package defpackage;

import java.util.WeakHashMap;
public final class uk6 implements Runnable {
    public final byte a;
    public final wk6 b;

    public uk6(wk6 wk6Var, byte b) {
        this.a = b;
        this.b = wk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wk6 wk6Var = this.b;
        switch (b) {
            case 0:
                py3 py3Var = wk6Var.c;
                if (py3Var != null) {
                    py3Var.setListSelectionHidden(true);
                    py3Var.requestLayout();
                    return;
                }
                return;
            default:
                py3 py3Var2 = wk6Var.c;
                if (py3Var2 != null) {
                    WeakHashMap weakHashMap = b3d.a;
                    if (py3Var2.isAttachedToWindow() && wk6Var.c.getCount() > wk6Var.c.getChildCount() && wk6Var.c.getChildCount() <= wk6Var.y) {
                        wk6Var.S.setInputMethodMode(2);
                        wk6Var.g();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
