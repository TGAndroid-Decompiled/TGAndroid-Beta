package defpackage;
public final class cf0 implements Runnable {
    public final byte a;
    public final yx4 b;
    public final Object c;

    public cf0(yx4 yx4Var, Object obj, byte b) {
        this.a = b;
        this.b = yx4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        yx4 yx4Var = this.b;
        switch (b) {
            case 0:
                if (yx4Var.a == 0) {
                    yx4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = yx4Var.a - 1;
                yx4Var.a = i;
                if (i == 0) {
                    yx4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
