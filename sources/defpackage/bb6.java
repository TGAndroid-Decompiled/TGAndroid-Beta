package defpackage;

import java.util.WeakHashMap;
public final class bb6 implements Runnable {
    public final byte a;
    public final db6 b;

    public bb6(db6 db6Var, byte b) {
        this.a = b;
        this.b = db6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        db6 db6Var = this.b;
        switch (b) {
            case 0:
                vt3 vt3Var = db6Var.c;
                if (vt3Var != null) {
                    vt3Var.setListSelectionHidden(true);
                    vt3Var.requestLayout();
                    return;
                }
                return;
            default:
                vt3 vt3Var2 = db6Var.c;
                if (vt3Var2 != null) {
                    WeakHashMap weakHashMap = fqf.a;
                    if (vt3Var2.isAttachedToWindow() && db6Var.c.getCount() > db6Var.c.getChildCount() && db6Var.c.getChildCount() <= db6Var.y) {
                        db6Var.S.setInputMethodMode(2);
                        db6Var.e();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
