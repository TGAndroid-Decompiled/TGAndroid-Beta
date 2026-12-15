package defpackage;
public final class if0 implements Runnable {
    public final byte a;
    public final qy4 b;
    public final Object c;

    public if0(qy4 qy4Var, Object obj, byte b) {
        this.a = b;
        this.b = qy4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        qy4 qy4Var = this.b;
        switch (b) {
            case 0:
                if (qy4Var.a == 0) {
                    qy4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = qy4Var.a - 1;
                qy4Var.a = i;
                if (i == 0) {
                    qy4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
