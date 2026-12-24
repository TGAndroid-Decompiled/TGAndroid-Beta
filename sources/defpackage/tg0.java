package defpackage;
public final class tg0 implements Runnable {
    public final byte a;
    public final y35 b;
    public final Object c;

    public tg0(y35 y35Var, Object obj, byte b) {
        this.a = b;
        this.b = y35Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        y35 y35Var = this.b;
        switch (b) {
            case 0:
                if (y35Var.a == 0) {
                    y35Var.t(obj);
                    return;
                }
                return;
            default:
                int i = y35Var.a - 1;
                y35Var.a = i;
                if (i == 0) {
                    y35Var.t(obj);
                    return;
                }
                return;
        }
    }
}
