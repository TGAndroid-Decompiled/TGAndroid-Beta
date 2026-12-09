package defpackage;
public final class hf0 implements Runnable {
    public final byte a;
    public final cy4 b;
    public final Object c;

    public hf0(cy4 cy4Var, Object obj, byte b) {
        this.a = b;
        this.b = cy4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        cy4 cy4Var = this.b;
        switch (b) {
            case 0:
                if (cy4Var.a == 0) {
                    cy4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = cy4Var.a - 1;
                cy4Var.a = i;
                if (i == 0) {
                    cy4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
