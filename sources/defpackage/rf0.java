package defpackage;
public final class rf0 implements Runnable {
    public final byte a;
    public final dx4 b;
    public final Object c;

    public rf0(dx4 dx4Var, Object obj, byte b) {
        this.a = b;
        this.b = dx4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        dx4 dx4Var = this.b;
        switch (b) {
            case 0:
                if (dx4Var.a == 0) {
                    dx4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = dx4Var.a - 1;
                dx4Var.a = i;
                if (i == 0) {
                    dx4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
