package defpackage;
public final class qg0 implements Runnable {
    public final byte a;
    public final t35 b;
    public final Object c;

    public qg0(t35 t35Var, Object obj, byte b) {
        this.a = b;
        this.b = t35Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        t35 t35Var = this.b;
        switch (b) {
            case 0:
                if (t35Var.a == 0) {
                    t35Var.t(obj);
                    return;
                }
                return;
            default:
                int i = t35Var.a - 1;
                t35Var.a = i;
                if (i == 0) {
                    t35Var.t(obj);
                    return;
                }
                return;
        }
    }
}
