package defpackage;
public final class fs8 implements Runnable {
    public final byte a;
    public final ns8 b;

    public fs8(ns8 ns8Var, boolean z) {
        this.a = (byte) 0;
        this.b = ns8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ns8 ns8Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new fs8(ns8Var, (byte) 3));
                pd2 pd2Var = ns8Var.P;
                if (pd2Var != null) {
                    pd2Var.setVisibility(0);
                    pd2 pd2Var2 = ns8Var.P;
                    pd2Var2.j6 = null;
                    pd2Var2.invalidate();
                }
                vu1 vu1Var = ns8Var.i0;
                if (vu1Var != null) {
                    nm.h3(vu1Var);
                    ns8Var.i0 = null;
                    return;
                }
                return;
            case 1:
                ns8Var.b(false);
                return;
            case 2:
                ns8Var.b(false);
                return;
            default:
                ns8Var.c();
                return;
        }
    }

    public fs8(ns8 ns8Var, byte b) {
        this.a = b;
        this.b = ns8Var;
    }
}
