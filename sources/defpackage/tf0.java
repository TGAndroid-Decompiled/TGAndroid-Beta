package defpackage;
public final class tf0 implements Runnable {
    public final byte a;
    public final u25 b;
    public final Object c;

    public tf0(u25 u25Var, Object obj, byte b) {
        this.a = b;
        this.b = u25Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        u25 u25Var = this.b;
        switch (b) {
            case 0:
                if (u25Var.a == 0) {
                    u25Var.t(obj);
                    return;
                }
                return;
            default:
                int i = u25Var.a - 1;
                u25Var.a = i;
                if (i == 0) {
                    u25Var.t(obj);
                    return;
                }
                return;
        }
    }
}
