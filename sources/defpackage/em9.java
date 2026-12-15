package defpackage;
public final class em9 implements Runnable {
    public final byte a;
    public final im9 b;

    public em9(im9 im9Var, byte b) {
        this.a = b;
        this.b = im9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        im9 im9Var = this.b;
        switch (b) {
            case 0:
                am9 am9Var = im9Var.c;
                if (!am9Var.k.isEmpty()) {
                    am9Var.k.clear();
                    am9Var.r();
                    return;
                }
                return;
            case 1:
                am9 am9Var2 = im9Var.c;
                if (!am9Var2.l.isEmpty()) {
                    am9Var2.l.clear();
                    am9Var2.r();
                    return;
                }
                return;
            case 2:
                am9 am9Var3 = im9Var.c;
                if (!am9Var3.m.isEmpty()) {
                    am9Var3.m.clear();
                    am9Var3.r();
                    return;
                }
                return;
            case 3:
                im9Var.c.w(zl9.b);
                return;
            case 4:
                im9Var.c.w(zl9.d);
                return;
            default:
                im9Var.c.w(zl9.e);
                return;
        }
    }
}
