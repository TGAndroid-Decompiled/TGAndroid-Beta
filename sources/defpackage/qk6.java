package defpackage;

import java.util.WeakHashMap;
public final class qk6 implements Runnable {
    public final byte a;
    public final sk6 b;

    public qk6(sk6 sk6Var, byte b) {
        this.a = b;
        this.b = sk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sk6 sk6Var = this.b;
        switch (b) {
            case 0:
                ly3 ly3Var = sk6Var.c;
                if (ly3Var != null) {
                    ly3Var.setListSelectionHidden(true);
                    ly3Var.requestLayout();
                    return;
                }
                return;
            default:
                ly3 ly3Var2 = sk6Var.c;
                if (ly3Var2 != null) {
                    WeakHashMap weakHashMap = sne.a;
                    if (ly3Var2.isAttachedToWindow() && sk6Var.c.getCount() > sk6Var.c.getChildCount() && sk6Var.c.getChildCount() <= sk6Var.y) {
                        sk6Var.S.setInputMethodMode(2);
                        sk6Var.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
