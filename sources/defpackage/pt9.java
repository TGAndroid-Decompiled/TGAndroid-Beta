package defpackage;
public final class pt9 implements Runnable {
    public final byte a;
    public final tm8 b;
    public final Exception c;

    public pt9(tm8 tm8Var, Exception exc, byte b) {
        this.a = b;
        this.b = tm8Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        tm8 tm8Var = this.b;
        switch (b) {
            case 0:
                ((zt9) tm8Var.b).h(exc);
                return;
            default:
                zt9 zt9Var = (zt9) tm8Var.b;
                zt9Var.m.a("recording segment interrupted in state=".concat(jm9.A(zt9Var.b0)), exc);
                int i = zt9Var.b0;
                if (i == 3) {
                    zt9Var.q();
                    return;
                } else if (i == 2) {
                    zt9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
