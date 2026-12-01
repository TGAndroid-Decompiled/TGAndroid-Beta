package defpackage;
public final class je0 implements Runnable {
    public final byte a;
    public final ow4 b;
    public final Object c;

    public je0(ow4 ow4Var, Object obj, byte b) {
        this.a = b;
        this.b = ow4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        ow4 ow4Var = this.b;
        switch (b) {
            case 0:
                if (ow4Var.a == 0) {
                    ow4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = ow4Var.a - 1;
                ow4Var.a = i;
                if (i == 0) {
                    ow4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
