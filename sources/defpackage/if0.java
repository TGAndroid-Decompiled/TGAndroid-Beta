package defpackage;
public final class if0 implements Runnable {
    public final byte a;
    public final ry4 b;
    public final Object c;

    public if0(ry4 ry4Var, Object obj, byte b) {
        this.a = b;
        this.b = ry4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        ry4 ry4Var = this.b;
        switch (b) {
            case 0:
                if (ry4Var.a == 0) {
                    ry4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = ry4Var.a - 1;
                ry4Var.a = i;
                if (i == 0) {
                    ry4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
