package defpackage;
public final class v03 implements Runnable {
    public final byte a;
    public final zd1 b;
    public final gd1 c;

    public v03(zd1 zd1Var, gd1 gd1Var, byte b) {
        this.a = b;
        this.b = zd1Var;
        this.c = gd1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gd1 gd1Var = this.c;
        zd1 zd1Var = this.b;
        switch (b) {
            case 0:
                zd1Var.a(gd1Var);
                return;
            default:
                zd1Var.a(gd1Var);
                return;
        }
    }
}
