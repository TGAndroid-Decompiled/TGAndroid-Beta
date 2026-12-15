package defpackage;
public final class if0 implements Runnable {
    public final byte a;
    public final oy4 b;
    public final Object c;

    public if0(oy4 oy4Var, Object obj, byte b) {
        this.a = b;
        this.b = oy4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        oy4 oy4Var = this.b;
        switch (b) {
            case 0:
                if (oy4Var.a == 0) {
                    oy4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = oy4Var.a - 1;
                oy4Var.a = i;
                if (i == 0) {
                    oy4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
