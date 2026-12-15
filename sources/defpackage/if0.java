package defpackage;
public final class if0 implements Runnable {
    public final byte a;
    public final ty4 b;
    public final Object c;

    public if0(ty4 ty4Var, Object obj, byte b) {
        this.a = b;
        this.b = ty4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        ty4 ty4Var = this.b;
        switch (b) {
            case 0:
                if (ty4Var.a == 0) {
                    ty4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = ty4Var.a - 1;
                ty4Var.a = i;
                if (i == 0) {
                    ty4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
