package defpackage;
public final class un4 implements Runnable {
    public final byte a;
    public final zn4 b;
    public final xx9 c;

    public un4(zn4 zn4Var, xx9 xx9Var, byte b) {
        this.a = b;
        this.b = zn4Var;
        this.c = xx9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xx9 xx9Var = this.c;
        zn4 zn4Var = this.b;
        zn4Var.getClass();
        switch (b) {
            case 0:
                bm.g3(new un4(zn4Var, xx9Var, (byte) 1), 320L);
                return;
            default:
                xx9Var.a(new gm3(zn4Var, (byte) 9));
                return;
        }
    }
}
