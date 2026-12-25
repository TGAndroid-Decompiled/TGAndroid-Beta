package defpackage;
public final class tg0 implements Runnable {
    public final byte a;
    public final w35 b;
    public final Object c;

    public tg0(w35 w35Var, Object obj, byte b) {
        this.a = b;
        this.b = w35Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        w35 w35Var = this.b;
        switch (b) {
            case 0:
                if (w35Var.a == 0) {
                    w35Var.t(obj);
                    return;
                }
                return;
            default:
                int i = w35Var.a - 1;
                w35Var.a = i;
                if (i == 0) {
                    w35Var.t(obj);
                    return;
                }
                return;
        }
    }
}
