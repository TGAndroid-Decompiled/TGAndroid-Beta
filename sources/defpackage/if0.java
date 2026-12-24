package defpackage;
public final class if0 implements Runnable {
    public final byte a;
    public final xy4 b;
    public final Object c;

    public if0(xy4 xy4Var, Object obj, byte b) {
        this.a = b;
        this.b = xy4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        xy4 xy4Var = this.b;
        switch (b) {
            case 0:
                if (xy4Var.a == 0) {
                    xy4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = xy4Var.a - 1;
                xy4Var.a = i;
                if (i == 0) {
                    xy4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
