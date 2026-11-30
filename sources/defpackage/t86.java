package defpackage;

import java.util.WeakHashMap;
public final class t86 implements Runnable {
    public final byte a;
    public final v86 b;

    public t86(v86 v86Var, byte b) {
        this.a = b;
        this.b = v86Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v86 v86Var = this.b;
        switch (b) {
            case 0:
                fs3 fs3Var = v86Var.c;
                if (fs3Var != null) {
                    fs3Var.setListSelectionHidden(true);
                    fs3Var.requestLayout();
                    return;
                }
                return;
            default:
                fs3 fs3Var2 = v86Var.c;
                if (fs3Var2 != null) {
                    WeakHashMap weakHashMap = zjc.a;
                    if (fs3Var2.isAttachedToWindow() && v86Var.c.getCount() > v86Var.c.getChildCount() && v86Var.c.getChildCount() <= v86Var.y) {
                        v86Var.P.setInputMethodMode(2);
                        v86Var.g();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
